package f60;

import android.annotation.SuppressLint;
import android.content.Context;
import android.view.ViewGroup;
import androidx.collection.m1;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.service.model.itinerary.Guest;
import com.google.common.collect.u0;
import com.google.common.collect.x;
import i50.m;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import x40.e;

/* JADX INFO: loaded from: hkdl-dex\classes9.dex */
@Metadata(d1 = {"\u0000x\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u000b\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u00032\u00020\u0003B\u0017\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u000f\u001a\u00020\n2\u0006\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0011\u001a\u00020\nH\u0007¢\u0006\u0004\b\u0011\u0010\fJ-\u0010\u0017\u001a\u00020\n2\u000e\u0010\u0014\u001a\n\u0012\u0004\u0012\u00020\u0013\u0018\u00010\u00122\u000e\u0010\u0016\u001a\n\u0012\u0004\u0012\u00020\u0015\u0018\u00010\u0012¢\u0006\u0004\b\u0017\u0010\u0018J\u001d\u0010\u0019\u001a\u00020\n2\u000e\u0010\u0014\u001a\n\u0012\u0004\u0012\u00020\u0015\u0018\u00010\u0012¢\u0006\u0004\b\u0019\u0010\u001aJ\u001f\u0010\u001f\u001a\u00020\u00022\u0006\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u001e\u001a\u00020\u001dH\u0016¢\u0006\u0004\b\u001f\u0010 J\u001f\u0010#\u001a\u00020\n2\u0006\u0010!\u001a\u00020\u00022\u0006\u0010\"\u001a\u00020\u001dH\u0016¢\u0006\u0004\b#\u0010$J\u000f\u0010%\u001a\u00020\u001dH\u0016¢\u0006\u0004\b%\u0010&J\u0017\u0010'\u001a\u00020\u001d2\u0006\u0010\"\u001a\u00020\u001dH\u0016¢\u0006\u0004\b'\u0010(R&\u0010+\u001a\b\u0012\u0004\u0012\u00020*0)8\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b+\u0010,\u0012\u0004\b/\u0010\f\u001a\u0004\b-\u0010.R\u0014\u00101\u001a\u0002008\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b1\u00102R\u001a\u00104\u001a\b\u0012\u0004\u0012\u0002030)8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b4\u0010,R\u001a\u00106\u001a\b\u0012\u0004\u0012\u00020\u0003058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b6\u00107R\u0018\u00108\u001a\u0004\u0018\u00010\r8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b8\u00109R\"\u0010;\u001a\u00020:8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b;\u0010<\u001a\u0004\b=\u0010>\"\u0004\b?\u0010@¨\u0006A"}, d2 = {"Lf60/c;", "Landroidx/recyclerview/widget/RecyclerView$h;", "Lm60/c;", "", "Landroid/content/Context;", "context", "Lx40/e;", "recommenderThemer", "<init>", "(Landroid/content/Context;Lx40/e;)V", "", "updateList", "()V", "Landroidx/recyclerview/widget/RecyclerView;", "recyclerView", "onAttachedToRecyclerView", "(Landroidx/recyclerview/widget/RecyclerView;)V", "dataSetChanged", "", "Lcom/disney/wdpro/service/model/itinerary/Guest;", "included", "Li50/m;", "linkedGuests", "L", "(Ljava/util/List;Ljava/util/List;)V", "M", "(Ljava/util/List;)V", "Landroid/view/ViewGroup;", "parent", "", "viewType", "K", "(Landroid/view/ViewGroup;I)Lm60/c;", "holder", "position", "J", "(Lm60/c;I)V", "getItemCount", "()I", "getItemViewType", "(I)I", "", "Lm60/b;", "items", "Ljava/util/List;", "getItems", "()Ljava/util/List;", "getItems$annotations", "Lm50/b$b;", "yourPartyViewItem", "Lm50/b$b;", "Lq50/b;", "includedGuests", "Landroidx/collection/m1;", "delegateAdapters", "Landroidx/collection/m1;", "recyclerParent", "Landroidx/recyclerview/widget/RecyclerView;", "Lm60/e;", "linkedGuestUtils", "Lm60/e;", "I", "()Lm60/e;", "setLinkedGuestUtils", "(Lm60/e;)V", "recommender-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nPeekViewPartyAdapter.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PeekViewPartyAdapter.kt\ncom/disney/wdpro/recommender/ui/peek_views/PeekViewPartyAdapter\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,166:1\n1878#2,3:167\n*S KotlinDebug\n*F\n+ 1 PeekViewPartyAdapter.kt\ncom/disney/wdpro/recommender/ui/peek_views/PeekViewPartyAdapter\n*L\n146#1:167,3\n*E\n"})
public final class c extends RecyclerView.h<m60.c> {
    private final m1<Object> delegateAdapters;
    private final List<q50.b> includedGuests;
    private final List<m60.b> items;
    private RecyclerView recyclerParent;
    private final m50.b.C0036b yourPartyViewItem;

    public c(Context context, e eVar) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(eVar, "recommenderThemer");
        ArrayList arrayListH = u0.h();
        Intrinsics.checkNotNullExpressionValue(arrayListH, "newArrayList(...)");
        this.items = arrayListH;
        this.yourPartyViewItem = new m50.b.C0036b(10031, x40.d.ItineraryPartyDescription, null, null, null, null, 60, null);
        ArrayList arrayListH2 = u0.h();
        Intrinsics.checkNotNullExpressionValue(arrayListH2, "newArrayList(...)");
        this.includedGuests = arrayListH2;
        this.delegateAdapters = new m1<>(0, 1, (DefaultConstructorMarker) null);
        Object applicationContext = context.getApplicationContext();
        Intrinsics.checkNotNull(applicationContext, "null cannot be cast to non-null type com.disney.wdpro.recommender.core.di.RecommenderComponentProvider");
        ((m40.b) applicationContext).a();
        throw null;
    }

    private final void updateList() {
        this.items.clear();
        this.yourPartyViewItem.g(x40.d.ItinerarySubmenuViewPartyHeaderAccessibility);
        this.items.add(this.yourPartyViewItem);
        ArrayList arrayListI = u0.i(x.m(this.includedGuests).q(q50.b.INSTANCE.c()));
        Intrinsics.checkNotNull(arrayListI);
        int i = 0;
        for (Object obj : arrayListI) {
            int i2 = i + 1;
            if (i < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            q50.b bVar = (q50.b) obj;
            bVar.c(i);
            bVar.b(arrayListI.size());
            i = i2;
        }
        this.items.addAll(arrayListI);
    }

    public final m60.e I() {
        Intrinsics.throwUninitializedPropertyAccessException("linkedGuestUtils");
        return null;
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

    /* JADX INFO: renamed from: K, reason: merged with bridge method [inline-methods] */
    public m60.c onCreateViewHolder(ViewGroup parent, int viewType) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        Object objE = this.delegateAdapters.e(viewType);
        Intrinsics.checkNotNull(objE, "null cannot be cast to non-null type com.disney.wdpro.commons.adapter.DelegateAdapter<com.disney.wdpro.recommender.ui.utils.AnimateRecyclerViewHolder, com.disney.wdpro.commons.adapter.RecyclerViewType>");
        RecyclerView.f0 f0VarOnCreateViewHolder = ((com.disney.wdpro.commons.adapter.c) objE).onCreateViewHolder(parent);
        Intrinsics.checkNotNullExpressionValue(f0VarOnCreateViewHolder, "onCreateViewHolder(...)");
        return (m60.c) f0VarOnCreateViewHolder;
    }

    public final void L(List<? extends Guest> included, List<? extends m> linkedGuests) {
        ArrayList arrayList = new ArrayList();
        if (included != null) {
            Iterator<? extends Guest> it = included.iterator();
            if (it.hasNext()) {
                it.next();
                I();
                throw null;
            }
        }
        M(arrayList);
    }

    public final void M(List<? extends m> included) {
        this.includedGuests.clear();
        if (included != null) {
            Iterator<? extends m> it = included.iterator();
            while (it.hasNext()) {
                this.includedGuests.add(new q50.b(it.next(), true));
            }
        }
        updateList();
        dataSetChanged();
    }

    @SuppressLint({"NotifyDataSetChanged"})
    public final void dataSetChanged() {
        notifyDataSetChanged();
    }

    public int getItemCount() {
        return this.items.size();
    }

    public int getItemViewType(int position) {
        return this.items.get(position).getViewType();
    }

    public void onAttachedToRecyclerView(RecyclerView recyclerView) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        super.onAttachedToRecyclerView(recyclerView);
        this.recyclerParent = recyclerView;
    }
}
