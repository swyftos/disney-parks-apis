package p50;

import android.annotation.SuppressLint;
import android.content.Context;
import android.view.ViewGroup;
import androidx.collection.m1;
import androidx.recyclerview.widget.RecyclerView;
import com.google.common.collect.u0;
import com.google.common.collect.x;
import i50.m;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import k60.e;
import kotlin.Metadata;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import s9.f;
import u80.g;
import x40.d;

/* JADX INFO: loaded from: hkdl-dex\classes9.dex */
@Metadata(d1 = {"\u0000\u0086\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u0000 P2\b\u0012\u0004\u0012\u00020\u00020\u00012\b\u0012\u0004\u0012\u00020\u00040\u00032\u00020\u0005:\u0002QRB\u0017\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\u001d\u0010\u0010\u001a\u00020\u000f2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\fH\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u0019\u0010\u0015\u001a\u0004\u0018\u00010\u00142\u0006\u0010\u0013\u001a\u00020\u0012H\u0002¢\u0006\u0004\b\u0015\u0010\u0016J\u0017\u0010\u0018\u001a\u00020\u00122\u0006\u0010\u0017\u001a\u00020\u0012H\u0002¢\u0006\u0004\b\u0018\u0010\u0019J\u000f\u0010\u001a\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u001a\u0010\u001bJ-\u0010\"\u001a\u00020\u000f2\f\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u001c0\f2\u0006\u0010\u001f\u001a\u00020\u001e2\u0006\u0010!\u001a\u00020 H\u0002¢\u0006\u0004\b\"\u0010#J\u000f\u0010$\u001a\u00020 H\u0002¢\u0006\u0004\b$\u0010%J)\u0010)\u001a\u00020\u000f2\f\u0010'\u001a\b\u0012\u0004\u0012\u00020&0\f2\f\u0010(\u001a\b\u0012\u0004\u0012\u00020\r0\f¢\u0006\u0004\b)\u0010*J\u000f\u0010+\u001a\u00020\u000fH\u0007¢\u0006\u0004\b+\u0010\u001bJ\u001f\u0010-\u001a\u00020\u000f2\u0006\u0010,\u001a\u00020\u00042\u0006\u0010\u0013\u001a\u00020\u0012H\u0016¢\u0006\u0004\b-\u0010.J\u001f\u00102\u001a\u00020\u00022\u0006\u00100\u001a\u00020/2\u0006\u00101\u001a\u00020\u0012H\u0016¢\u0006\u0004\b2\u00103J\u001f\u00105\u001a\u00020\u000f2\u0006\u00104\u001a\u00020\u00022\u0006\u0010\u0017\u001a\u00020\u0012H\u0016¢\u0006\u0004\b5\u00106J\u001f\u00107\u001a\u00020\u000f2\u0006\u0010,\u001a\u00020\u00042\u0006\u0010\u0013\u001a\u00020\u0012H\u0016¢\u0006\u0004\b7\u0010.J\u000f\u00108\u001a\u00020\u0012H\u0016¢\u0006\u0004\b8\u00109J\u0017\u0010:\u001a\u00020\u00122\u0006\u0010\u0017\u001a\u00020\u0012H\u0016¢\u0006\u0004\b:\u0010\u0019J\u0017\u0010;\u001a\u00020 2\u0006\u0010\u0017\u001a\u00020\u0012H\u0016¢\u0006\u0004\b;\u0010<J\u000f\u0010=\u001a\u00020\u0012H\u0016¢\u0006\u0004\b=\u00109J\u0017\u0010>\u001a\u00020\u00122\u0006\u0010\u0017\u001a\u00020\u0012H\u0016¢\u0006\u0004\b>\u0010\u0019R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010?R&\u0010B\u001a\b\u0012\u0004\u0012\u00020A0@8\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\bB\u0010C\u0012\u0004\bF\u0010\u001b\u001a\u0004\bD\u0010ER\u001a\u0010H\u001a\b\u0012\u0004\u0012\u00020\u00050G8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bH\u0010IR\u0014\u0010J\u001a\u00020\u00128\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bJ\u0010\u0018R\u001c\u0010K\u001a\b\u0012\u0004\u0012\u00020\u001c0@8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bK\u0010CR\u001a\u0010M\u001a\b\u0012\u0004\u0012\u00020L0@8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bM\u0010CR\u0014\u0010N\u001a\u00020L8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bN\u0010O¨\u0006S"}, d2 = {"Lp50/c;", "Landroidx/recyclerview/widget/RecyclerView$h;", "Lm60/c;", "Lu80/g;", "Landroidx/recyclerview/widget/RecyclerView$f0;", "", "Landroid/content/Context;", "context", "Lr40/b;", "actions", "<init>", "(Landroid/content/Context;Lr40/b;)V", "", "Li50/a;", "conflicts", "", "updateGuestConflicts", "(Ljava/util/List;)V", "", "viewType", "Lcom/disney/wdpro/commons/adapter/g;", "getStickyHeaderItem", "(I)Lcom/disney/wdpro/commons/adapter/g;", "position", "I", "(I)I", "updateList", "()V", "Lp50/b;", "conflictGuestItems", "Lm50/b$b;", "conflictHeader", "", "isInConflict", "M", "(Ljava/util/List;Lm50/b$b;Z)V", "hasConflicts", "()Z", "Li50/m;", "guestsInParty", "initialConflicts", "L", "(Ljava/util/List;Ljava/util/List;)V", "dataSetChanged", "viewHolder", "onBindStickyHeaderViewHolder", "(Landroidx/recyclerview/widget/RecyclerView$f0;I)V", "Landroid/view/ViewGroup;", "parent", "type", "K", "(Landroid/view/ViewGroup;I)Lm60/c;", "holder", "J", "(Lm60/c;I)V", "onBindHeaderViewHolder", "getNextHeaderOffset", "()I", "getHeaderType", "isHeader", "(I)Z", "getItemCount", "getItemViewType", "Lr40/b;", "", "Lm60/b;", "items", "Ljava/util/List;", "getItems", "()Ljava/util/List;", "getItems$annotations", "Landroidx/collection/m1;", "delegateAdapters", "Landroidx/collection/m1;", "nextHeaderOffset", "allGuestItems", "Lp50/c$a;", "conflictBuckets", "readyToGoBucket", "Lp50/c$a;", "Companion", "a", "b", "recommender-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nConflictMainAdapter.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ConflictMainAdapter.kt\ncom/disney/wdpro/recommender/ui/conflicts/ConflictMainAdapter\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 4 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n*L\n1#1,441:1\n1878#2,3:442\n1869#2,2:445\n1563#2:447\n1634#2,2:448\n1636#2:451\n1869#2,2:452\n1869#2:454\n295#2,2:455\n1870#2:459\n774#2:460\n865#2,2:461\n1869#2,2:463\n1869#2,2:465\n1869#2,2:467\n360#2,7:469\n1869#2,2:476\n295#2,2:478\n1#3:450\n13805#4,2:457\n*S KotlinDebug\n*F\n+ 1 ConflictMainAdapter.kt\ncom/disney/wdpro/recommender/ui/conflicts/ConflictMainAdapter\n*L\n88#1:442,3\n147#1:445,2\n159#1:447\n159#1:448,2\n159#1:451\n172#1:452,2\n174#1:454\n176#1:455,2\n174#1:459\n193#1:460\n193#1:461,2\n310#1:463,2\n334#1:465,2\n342#1:467,2\n366#1:469,7\n372#1:476,2\n395#1:478,2\n182#1:457,2\n*E\n"})
public final class c extends RecyclerView.h<m60.c> implements g<RecyclerView.f0> {
    private final r40.b actions;
    private List<b> allGuestItems;
    private final List<a> conflictBuckets;
    private final m1<Object> delegateAdapters;
    private final List<m60.b> items;
    private final int nextHeaderOffset;
    private final a readyToGoBucket;
    public static final int $stable = 8;

    @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0002\u0018\u00002\u00020\u0001B5\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\t\u0010\nR\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u000b\u001a\u0004\b\f\u0010\rR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010R\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u0007\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013R\u0019\u0010\b\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\b\u0010\u0011\u001a\u0004\b\u0014\u0010\u0013R(\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00160\u00158\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001a\"\u0004\b\u001b\u0010\u001cR\u0017\u0010\u001e\u001a\u00020\u001d8\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b \u0010!¨\u0006\""}, d2 = {"Lp50/c$a;", "", "Lc40/a$a;", "type", "", "viewType", "Lx40/d;", "headerStringType", "subHeaderStringType", "<init>", "(Lc40/a$a;ILx40/d;Lx40/d;)V", "Lc40/a$a;", "c", "()Lc40/a$a;", "I", "d", "()I", "Lx40/d;", "getHeaderStringType", "()Lx40/d;", "getSubHeaderStringType", "", "Lp50/b;", "items", "Ljava/util/List;", "b", "()Ljava/util/List;", "e", "(Ljava/util/List;)V", "Lm50/b$b;", "headerItem", "Lm50/b$b;", "a", "()Lm50/b$b;", "recommender-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    private static final class a {
        private final m50.b.C0036b headerItem;
        private final d headerStringType;
        private List<b> items;
        private final d subHeaderStringType;
        private final c40.a.EnumC0003a type;
        private final int viewType;

        public a() {
            this(null, 0, null, null, 15, null);
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final m50.b.C0036b getHeaderItem() {
            return this.headerItem;
        }

        public final List<b> b() {
            return this.items;
        }

        /* JADX INFO: renamed from: c, reason: from getter */
        public final c40.a.EnumC0003a getType() {
            return this.type;
        }

        /* JADX INFO: renamed from: d, reason: from getter */
        public final int getViewType() {
            return this.viewType;
        }

        public final void e(List<b> list) {
            Intrinsics.checkNotNullParameter(list, "<set-?>");
            this.items = list;
        }

        public a(c40.a.EnumC0003a enumC0003a, int i, d dVar, d dVar2) {
            this.type = enumC0003a;
            this.viewType = i;
            this.headerStringType = dVar;
            this.subHeaderStringType = dVar2;
            this.items = new ArrayList();
            this.headerItem = new m50.b.C0036b(i, dVar, null, dVar2, null, null, 52, null);
        }

        public /* synthetic */ a(c40.a.EnumC0003a enumC0003a, int i, d dVar, d dVar2, int i2, DefaultConstructorMarker defaultConstructorMarker) {
            this((i2 & 1) != 0 ? null : enumC0003a, (i2 & 2) != 0 ? 0 : i, (i2 & 4) != 0 ? null : dVar, (i2 & 8) != 0 ? null : dVar2);
        }
    }

    public c(Context context, r40.b bVar) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(bVar, "actions");
        this.actions = bVar;
        this.nextHeaderOffset = context.getResources().getDimensionPixelOffset(b40.c.recommender_shadow_height) + context.getResources().getDimensionPixelOffset(b40.c.recommender_hr_height);
        this.allGuestItems = new ArrayList();
        this.conflictBuckets = new ArrayList();
        Object applicationContext = context.getApplicationContext();
        Intrinsics.checkNotNull(applicationContext, "null cannot be cast to non-null type com.disney.wdpro.recommender.core.di.RecommenderComponentProvider");
        ((m40.b) applicationContext).a();
        throw null;
    }

    private final int I(int position) {
        Object next;
        Iterator<T> it = this.conflictBuckets.iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (((a) next).getHeaderItem().getViewType() != position);
        a aVar = (a) next;
        if (aVar != null) {
            return aVar.getViewType();
        }
        if (this.readyToGoBucket.getHeaderItem().getViewType() == position) {
            return this.readyToGoBucket.getHeaderItem().getViewType();
        }
        return -1;
    }

    private final void M(List<b> conflictGuestItems, m50.b.C0036b conflictHeader, boolean isInConflict) {
        this.items.add(conflictHeader);
        if (conflictGuestItems.isEmpty()) {
            return;
        }
        ArrayList arrayListI = u0.i(x.m(conflictGuestItems).q(b.INSTANCE.c()));
        Intrinsics.checkNotNullExpressionValue(arrayListI, "newArrayList(...)");
        List mutableList = CollectionsKt.toMutableList(arrayListI);
        Iterator it = mutableList.iterator();
        while (it.hasNext()) {
            ((b) it.next()).b(isInConflict);
        }
        this.items.addAll(mutableList);
    }

    private final com.disney.wdpro.commons.adapter.g getStickyHeaderItem(int viewType) {
        Object next;
        Iterator<T> it = this.conflictBuckets.iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (((a) next).getViewType() != viewType);
        a aVar = (a) next;
        if (aVar != null) {
            return aVar.getHeaderItem();
        }
        if (this.readyToGoBucket.getViewType() == viewType) {
            return this.readyToGoBucket.getHeaderItem();
        }
        return null;
    }

    private final boolean hasConflicts() {
        Iterator<T> it = this.conflictBuckets.iterator();
        while (it.hasNext()) {
            if (!((a) it.next()).b().isEmpty()) {
                return true;
            }
        }
        return false;
    }

    private final void updateGuestConflicts(List<i50.a> conflicts) {
        Object next;
        Object next2;
        List<b> listB;
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = this.conflictBuckets.iterator();
        while (it.hasNext()) {
            ((a) it.next()).b().clear();
        }
        for (i50.a aVar : conflicts) {
            Iterator<T> it2 = this.conflictBuckets.iterator();
            do {
                if (!it2.hasNext()) {
                    next = null;
                    break;
                }
                next = it2.next();
            } while (((a) next).getType() != f.a(aVar.getConflictType()));
            a aVar2 = (a) next;
            for (String str : aVar.getGuestIds()) {
                Iterator<T> it3 = this.allGuestItems.iterator();
                do {
                    if (!it3.hasNext()) {
                        next2 = null;
                        break;
                    }
                    next2 = it3.next();
                } while (!Intrinsics.areEqual(((b) next2).getGuest().getGuestId(), str));
                b bVar = (b) next2;
                if (bVar != null) {
                    if (aVar2 != null && (listB = aVar2.b()) != null) {
                        listB.add(bVar);
                    }
                    arrayList.add(bVar);
                }
            }
        }
        a aVar3 = this.readyToGoBucket;
        List<b> list = this.allGuestItems;
        ArrayList arrayList2 = new ArrayList();
        for (Object obj : list) {
            if (!arrayList.contains((b) obj)) {
                arrayList2.add(obj);
            }
        }
        aVar3.e(CollectionsKt.toMutableList(arrayList2));
        updateList();
        dataSetChanged();
    }

    private final void updateList() {
        this.items.clear();
        if (hasConflicts()) {
            for (a aVar : this.conflictBuckets) {
                if (!aVar.b().isEmpty()) {
                    M(aVar.b(), aVar.getHeaderItem(), true);
                }
            }
        }
        if (this.readyToGoBucket.b().isEmpty()) {
            return;
        }
        M(this.readyToGoBucket.b(), this.readyToGoBucket.getHeaderItem(), false);
    }

    /* JADX INFO: renamed from: J, reason: merged with bridge method [inline-methods] */
    public void onBindViewHolder(m60.c holder, int position) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        m60.b bVar = this.items.get(position);
        holder.setAnimate(true);
        Object objE = this.delegateAdapters.e(bVar.getViewType());
        Intrinsics.checkNotNull(objE, "null cannot be cast to non-null type com.disney.wdpro.commons.adapter.DelegateAdapter<com.disney.wdpro.recommender.ui.utils.AnimateRecyclerViewHolder, com.disney.wdpro.commons.adapter.RecyclerViewType>");
        ((com.disney.wdpro.commons.adapter.c) objE).onBindViewHolder(holder, bVar);
    }

    @Override // u80.g
    /* JADX INFO: renamed from: K, reason: merged with bridge method [inline-methods] */
    public m60.c onCreateViewHolder(ViewGroup parent, int type) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        Object objE = this.delegateAdapters.e(type);
        Intrinsics.checkNotNull(objE, "null cannot be cast to non-null type com.disney.wdpro.commons.adapter.DelegateAdapter<com.disney.wdpro.recommender.ui.utils.AnimateRecyclerViewHolder, com.disney.wdpro.commons.adapter.RecyclerViewType>");
        RecyclerView.f0 f0VarOnCreateViewHolder = ((com.disney.wdpro.commons.adapter.c) objE).onCreateViewHolder(parent);
        Intrinsics.checkNotNullExpressionValue(f0VarOnCreateViewHolder, "onCreateViewHolder(...)");
        return (m60.c) f0VarOnCreateViewHolder;
    }

    public final void L(List<? extends m> guestsInParty, List<i50.a> initialConflicts) {
        i50.c conflictType;
        Object next;
        Intrinsics.checkNotNullParameter(guestsInParty, "guestsInParty");
        Intrinsics.checkNotNullParameter(initialConflicts, "initialConflicts");
        List<? extends m> list = guestsInParty;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
        for (m mVar : list) {
            Iterator<T> it = initialConflicts.iterator();
            do {
                conflictType = null;
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
            } while (!ArraysKt.contains(((i50.a) next).getGuestIds(), mVar.getGuestId()));
            i50.a aVar = (i50.a) next;
            if (aVar != null) {
                conflictType = aVar.getConflictType();
            }
            arrayList.add(new b(mVar, conflictType));
        }
        this.allGuestItems.addAll(arrayList);
        updateGuestConflicts(initialConflicts);
    }

    @SuppressLint({"NotifyDataSetChanged"})
    public final void dataSetChanged() {
        notifyDataSetChanged();
    }

    @Override // u80.g
    public int getHeaderType(int position) {
        return I(position);
    }

    @Override // u80.g
    public int getItemCount() {
        return this.items.size();
    }

    public int getItemViewType(int position) {
        return this.items.get(position).getViewType();
    }

    @Override // u80.g
    public int getNextHeaderOffset() {
        return this.nextHeaderOffset;
    }

    @Override // u80.g
    public boolean isHeader(int position) {
        return true;
    }

    @Override // u80.g
    public void onBindHeaderViewHolder(RecyclerView.f0 viewHolder, int viewType) {
        Intrinsics.checkNotNullParameter(viewHolder, "viewHolder");
        com.disney.wdpro.commons.adapter.g stickyHeaderItem = getStickyHeaderItem(viewType);
        if (stickyHeaderItem != null) {
            Object objE = this.delegateAdapters.e(stickyHeaderItem.getViewType());
            Intrinsics.checkNotNull(objE, "null cannot be cast to non-null type com.disney.wdpro.recommender.ui.sticky_headers.ViewTypeStickyHeaderDelegateAdapter<androidx.recyclerview.widget.RecyclerView.ViewHolder, com.disney.wdpro.commons.adapter.RecyclerViewType>");
            ((e) objE).onBindViewHolder(viewHolder, stickyHeaderItem);
        }
    }

    @Override // u80.g
    public void onBindStickyHeaderViewHolder(RecyclerView.f0 viewHolder, int viewType) {
        Intrinsics.checkNotNullParameter(viewHolder, "viewHolder");
        com.disney.wdpro.commons.adapter.g stickyHeaderItem = getStickyHeaderItem(viewType);
        if (stickyHeaderItem != null) {
            Object objE = this.delegateAdapters.e(stickyHeaderItem.getViewType());
            Intrinsics.checkNotNull(objE, "null cannot be cast to non-null type com.disney.wdpro.recommender.ui.sticky_headers.ViewTypeStickyHeaderDelegateAdapter<androidx.recyclerview.widget.RecyclerView.ViewHolder, com.disney.wdpro.commons.adapter.RecyclerViewType>");
            ((e) objE).onBindStickyHeaderViewHolder(viewHolder, stickyHeaderItem);
        }
    }
}
