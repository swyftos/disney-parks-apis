package s50;

import android.annotation.SuppressLint;
import android.content.Context;
import android.view.ViewGroup;
import androidx.collection.m1;
import androidx.recyclerview.widget.RecyclerView;
import i50.NextAvailEAExperience;
import i50.k;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.ArraysKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import u80.g;

/* JADX INFO: loaded from: hkdl-dex\classes9.dex */
@Metadata(d1 = {"\u0000\u008c\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0010!\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u00012\b\u0012\u0004\u0012\u00020\u00020\u00032\u00020\u0004B\u0017\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000e\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u000e\u0010\rJ\u0019\u0010\u0012\u001a\u0004\u0018\u00010\u00112\u0006\u0010\u0010\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u001f\u0010\u0016\u001a\u00020\u00022\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0010\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0016\u0010\u0017J\u001f\u0010\u001a\u001a\u00020\u000b2\u0006\u0010\u0018\u001a\u00020\u00022\u0006\u0010\u0019\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u001a\u0010\u001bJ\u001f\u0010\u001d\u001a\u00020\u000b2\u0006\u0010\u001c\u001a\u00020\u00022\u0006\u0010\u0010\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u001d\u0010\u001bJ\u001f\u0010\u001e\u001a\u00020\u000b2\u0006\u0010\u001c\u001a\u00020\u00022\u0006\u0010\u0010\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u001e\u0010\u001bJ\u0017\u0010\u001f\u001a\u00020\u000f2\u0006\u0010\u0019\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u001f\u0010 J\u0017\u0010\"\u001a\u00020!2\u0006\u0010\u0019\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\"\u0010#J\u000f\u0010$\u001a\u00020\u000fH\u0016¢\u0006\u0004\b$\u0010%J\u000f\u0010&\u001a\u00020\u000fH\u0016¢\u0006\u0004\b&\u0010%J\u0017\u0010'\u001a\u00020\u000f2\u0006\u0010\u0019\u001a\u00020\u000fH\u0016¢\u0006\u0004\b'\u0010 J+\u0010,\u001a\u00020\u000b2\f\u0010*\u001a\b\u0012\u0004\u0012\u00020)0(2\u000e\u0010+\u001a\n\u0012\u0004\u0012\u00020)\u0018\u00010(¢\u0006\u0004\b,\u0010-J+\u00101\u001a\u00020\u000b2\f\u0010*\u001a\b\u0012\u0004\u0012\u00020.0(2\u000e\u00100\u001a\n\u0012\u0004\u0012\u00020/\u0018\u00010(¢\u0006\u0004\b1\u00102J\u000f\u00103\u001a\u00020\u000bH\u0007¢\u0006\u0004\b3\u0010\rR\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u00104R\u0014\u0010\b\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u00105R\u0014\u00106\u001a\u00020\u000f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b6\u00107R.\u00109\u001a\b\u0012\u0004\u0012\u00020\u0011088\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\b9\u0010:\u0012\u0004\b?\u0010\r\u001a\u0004\b;\u0010<\"\u0004\b=\u0010>R\u001a\u0010B\u001a\b\u0012\u0004\u0012\u00020A0@8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bB\u0010CR\u0014\u0010E\u001a\u00020D8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bE\u0010FR\u0014\u0010G\u001a\u00020D8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bG\u0010FR\u0014\u0010H\u001a\u00020D8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bH\u0010FR\u0014\u0010I\u001a\u00020D8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bI\u0010FR\"\u0010K\u001a\u00020J8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\bK\u0010L\u001a\u0004\bM\u0010N\"\u0004\bO\u0010PR\"\u0010R\u001a\u00020Q8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\bR\u0010S\u001a\u0004\b7\u0010T\"\u0004\bU\u0010V¨\u0006W"}, d2 = {"Ls50/c;", "Landroidx/recyclerview/widget/RecyclerView$h;", "Landroidx/recyclerview/widget/RecyclerView$f0;", "Lu80/g;", "Ls50/a;", "Landroid/content/Context;", "context", "Lr40/c;", "actions", "<init>", "(Landroid/content/Context;Lr40/c;)V", "", "K", "()V", "L", "", "viewType", "Lcom/disney/wdpro/commons/adapter/g;", "getStickyHeaderItem", "(I)Lcom/disney/wdpro/commons/adapter/g;", "Landroid/view/ViewGroup;", "parent", "onCreateViewHolder", "(Landroid/view/ViewGroup;I)Landroidx/recyclerview/widget/RecyclerView$f0;", "holder", "position", "onBindViewHolder", "(Landroidx/recyclerview/widget/RecyclerView$f0;I)V", "viewHolder", "onBindStickyHeaderViewHolder", "onBindHeaderViewHolder", "getHeaderType", "(I)I", "", "isHeader", "(I)Z", "getNextHeaderOffset", "()I", "getItemCount", "getItemViewType", "", "Li50/k;", "availableEAExperiences", "unavailableEAExperiences", "M", "([Li50/k;[Li50/k;)V", "Li50/t;", "", "unavailableEAExperienceFacilityIds", "N", "([Li50/t;[Ljava/lang/String;)V", "dataSetChanged", "Landroid/content/Context;", "Lr40/c;", "nextHeaderOffset", "I", "", "items", "Ljava/util/List;", "getItems", "()Ljava/util/List;", "setItems", "(Ljava/util/List;)V", "getItems$annotations", "Landroidx/collection/m1;", "", "delegateAdapters", "Landroidx/collection/m1;", "Lm50/b$b;", "getExpeditedAccessHeaderViewItem", "Lm50/b$b;", "getExpeditedAccessStandbyHeaderViewItem", "getFlexExpeditedAccessHeaderViewItem", "getFlexExpeditedAccessStandbyHeaderViewItem", "Lx40/e;", "themer", "Lx40/e;", "J", "()Lx40/e;", "setThemer", "(Lx40/e;)V", "Ls40/a;", "facilityManager", "Ls40/a;", "()Ls40/a;", "setFacilityManager", "(Ls40/a;)V", "recommender-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nGetExpeditedAccessMainAdapter.kt\nKotlin\n*S Kotlin\n*F\n+ 1 GetExpeditedAccessMainAdapter.kt\ncom/disney/wdpro/recommender/ui/get_ea/GetExpeditedAccessMainAdapter\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n+ 4 ArraysJVM.kt\nkotlin/collections/ArraysKt__ArraysJVMKt\n*L\n1#1,403:1\n360#2,7:404\n360#2,7:411\n11561#3:418\n11896#3,3:419\n6271#3,2:424\n13805#3,2:426\n11561#3:428\n11896#3,3:429\n6271#3,2:434\n13805#3,2:436\n11561#3:438\n11896#3,3:439\n6271#3,2:444\n13805#3,2:446\n11561#3:448\n11896#3,3:449\n6271#3,2:454\n13805#3,2:456\n11561#3:458\n11896#3,3:459\n6271#3,2:464\n13805#3,2:466\n6271#3,2:470\n13805#3,2:472\n37#4,2:422\n37#4,2:432\n37#4,2:442\n37#4,2:452\n37#4,2:462\n37#4,2:468\n*S KotlinDebug\n*F\n+ 1 GetExpeditedAccessMainAdapter.kt\ncom/disney/wdpro/recommender/ui/get_ea/GetExpeditedAccessMainAdapter\n*L\n189#1:404,7\n190#1:411,7\n227#1:418\n227#1:419,3\n231#1:424,2\n232#1:426,2\n248#1:428\n248#1:429,3\n252#1:434,2\n253#1:436,2\n280#1:438\n280#1:439,3\n284#1:444,2\n285#1:446,2\n301#1:448\n301#1:449,3\n305#1:454,2\n306#1:456,2\n332#1:458\n332#1:459,3\n336#1:464,2\n340#1:466,2\n367#1:470,2\n368#1:472,2\n230#1:422,2\n251#1:432,2\n283#1:442,2\n304#1:452,2\n335#1:462,2\n366#1:468,2\n*E\n"})
public final class c extends RecyclerView.h<RecyclerView.f0> implements g<RecyclerView.f0>, a {
    private final r40.c actions;
    private final Context context;
    private final m1<Object> delegateAdapters;
    private final m50.b.C0036b getExpeditedAccessHeaderViewItem;
    private final m50.b.C0036b getExpeditedAccessStandbyHeaderViewItem;
    private final m50.b.C0036b getFlexExpeditedAccessHeaderViewItem;
    private final m50.b.C0036b getFlexExpeditedAccessStandbyHeaderViewItem;
    private List<com.disney.wdpro.commons.adapter.g> items;
    private final int nextHeaderOffset;

    public c(Context context, r40.c cVar) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(cVar, "actions");
        this.context = context;
        this.actions = cVar;
        this.nextHeaderOffset = context.getResources().getDimensionPixelOffset(b40.c.recommender_shadow_height) + context.getResources().getDimensionPixelOffset(b40.c.recommender_hr_height);
        this.items = new ArrayList();
        this.delegateAdapters = new m1<>(0, 1, (DefaultConstructorMarker) null);
        this.getExpeditedAccessHeaderViewItem = new m50.b.C0036b(10070, x40.d.GetExpeditedAccessHeaderTitle, null, x40.d.GetExpeditedAccessHeaderDescription, null, null, 52, null);
        this.getExpeditedAccessStandbyHeaderViewItem = new m50.b.C0036b(10072, x40.d.GetExpeditedAccessStandbyHeaderTitle, null, x40.d.GetExpeditedAccessStandbyHeaderDescription, null, null, 52, null);
        this.getFlexExpeditedAccessHeaderViewItem = new m50.b.C0036b(10074, x40.d.GetFlexExpeditedAccessHeaderTitle, null, x40.d.GetFlexExpeditedAccessHeaderDescription, null, null, 52, null);
        this.getFlexExpeditedAccessStandbyHeaderViewItem = new m50.b.C0036b(10075, x40.d.GetFlexExpeditedAccessStandbyHeaderTitle, null, x40.d.GetFlexExpeditedAccessStandbyHeaderDescription, null, null, 52, null);
        Object applicationContext = context.getApplicationContext();
        Intrinsics.checkNotNull(applicationContext, "null cannot be cast to non-null type com.disney.wdpro.recommender.core.di.RecommenderComponentProvider");
        ((m40.b) applicationContext).a();
        throw null;
    }

    private final void K() {
        this.delegateAdapters.b();
        this.delegateAdapters.m(54321111, new m50.c(this.context));
        m1<Object> m1Var = this.delegateAdapters;
        int viewType = this.getExpeditedAccessHeaderViewItem.getViewType();
        J();
        m1Var.m(viewType, new m50.b(null));
        this.delegateAdapters.m(10071, new b(this.context, this));
        m1<Object> m1Var2 = this.delegateAdapters;
        int viewType2 = this.getExpeditedAccessStandbyHeaderViewItem.getViewType();
        J();
        m1Var2.m(viewType2, new m50.b(null));
        this.delegateAdapters.m(10073, new d(this.context));
    }

    private final void L() {
        this.delegateAdapters.b();
        m1<Object> m1Var = this.delegateAdapters;
        int viewType = this.getFlexExpeditedAccessHeaderViewItem.getViewType();
        J();
        m1Var.m(viewType, new m50.b(null));
        this.delegateAdapters.m(10076, new e(this.context, this));
        m1<Object> m1Var2 = this.delegateAdapters;
        int viewType2 = this.getFlexExpeditedAccessStandbyHeaderViewItem.getViewType();
        J();
        m1Var2.m(viewType2, new m50.b(null));
        this.delegateAdapters.m(10077, new f(this.context));
    }

    private final com.disney.wdpro.commons.adapter.g getStickyHeaderItem(int viewType) {
        if (viewType == this.getExpeditedAccessHeaderViewItem.getViewType()) {
            return this.getExpeditedAccessHeaderViewItem;
        }
        if (viewType == this.getExpeditedAccessStandbyHeaderViewItem.getViewType()) {
            return this.getExpeditedAccessStandbyHeaderViewItem;
        }
        if (viewType == this.getFlexExpeditedAccessHeaderViewItem.getViewType()) {
            return this.getFlexExpeditedAccessHeaderViewItem;
        }
        if (viewType == this.getFlexExpeditedAccessStandbyHeaderViewItem.getViewType()) {
            return this.getFlexExpeditedAccessStandbyHeaderViewItem;
        }
        return null;
    }

    public final s40.a I() {
        Intrinsics.throwUninitializedPropertyAccessException("facilityManager");
        return null;
    }

    public final x40.e J() {
        Intrinsics.throwUninitializedPropertyAccessException("themer");
        return null;
    }

    public final void M(k[] availableEAExperiences, k[] unavailableEAExperiences) {
        Intrinsics.checkNotNullParameter(availableEAExperiences, "availableEAExperiences");
        K();
        this.items.clear();
        int i = 0;
        if (!(availableEAExperiences.length == 0)) {
            this.items.add(this.getExpeditedAccessHeaderViewItem);
            ArrayList arrayList = new ArrayList(availableEAExperiences.length);
            int length = availableEAExperiences.length;
            while (i < length) {
                arrayList.add(availableEAExperiences[i].getFacilityId());
                i++;
            }
            I();
            throw null;
        }
        if (unavailableEAExperiences == null || unavailableEAExperiences.length == 0) {
            dataSetChanged();
            return;
        }
        this.items.add(this.getExpeditedAccessStandbyHeaderViewItem);
        ArrayList arrayList2 = new ArrayList(unavailableEAExperiences.length);
        int length2 = unavailableEAExperiences.length;
        while (i < length2) {
            arrayList2.add(unavailableEAExperiences[i].getFacilityId());
            i++;
        }
        I();
        throw null;
    }

    public final void N(NextAvailEAExperience[] availableEAExperiences, String[] unavailableEAExperienceFacilityIds) {
        Intrinsics.checkNotNullParameter(availableEAExperiences, "availableEAExperiences");
        L();
        this.items.clear();
        if (availableEAExperiences.length == 0) {
            if (unavailableEAExperienceFacilityIds == null || unavailableEAExperienceFacilityIds.length == 0) {
                dataSetChanged();
                return;
            }
            this.items.add(this.getFlexExpeditedAccessStandbyHeaderViewItem);
            ArraysKt.toList(unavailableEAExperienceFacilityIds);
            I();
            throw null;
        }
        this.items.add(this.getFlexExpeditedAccessHeaderViewItem);
        ArrayList arrayList = new ArrayList(availableEAExperiences.length);
        for (NextAvailEAExperience nextAvailEAExperience : availableEAExperiences) {
            arrayList.add(nextAvailEAExperience.getFacilityId());
        }
        I();
        throw null;
    }

    @SuppressLint({"NotifyDataSetChanged"})
    public final void dataSetChanged() {
        notifyDataSetChanged();
    }

    @Override // u80.g
    public int getHeaderType(int position) {
        if (position <= 0) {
            return -1;
        }
        Iterator<com.disney.wdpro.commons.adapter.g> it = this.items.iterator();
        int i = 0;
        int i2 = 0;
        while (true) {
            if (!it.hasNext()) {
                i2 = -1;
                break;
            }
            if (it.next().getViewType() == this.getExpeditedAccessHeaderViewItem.getViewType()) {
                break;
            }
            i2++;
        }
        Iterator<com.disney.wdpro.commons.adapter.g> it2 = this.items.iterator();
        while (true) {
            if (!it2.hasNext()) {
                i = -1;
                break;
            }
            if (it2.next().getViewType() == this.getExpeditedAccessStandbyHeaderViewItem.getViewType()) {
                break;
            }
            i++;
        }
        if (i == -1 || position < i) {
            return (i2 == -1 || position < i2) ? -1 : 10070;
        }
        return 10072;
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
            ((k60.e) objE).onBindViewHolder(viewHolder, stickyHeaderItem);
        }
    }

    @Override // u80.g
    public void onBindStickyHeaderViewHolder(RecyclerView.f0 viewHolder, int viewType) {
        Intrinsics.checkNotNullParameter(viewHolder, "viewHolder");
        com.disney.wdpro.commons.adapter.g stickyHeaderItem = getStickyHeaderItem(viewType);
        if (stickyHeaderItem != null) {
            Object objE = this.delegateAdapters.e(stickyHeaderItem.getViewType());
            Intrinsics.checkNotNull(objE, "null cannot be cast to non-null type com.disney.wdpro.recommender.ui.sticky_headers.ViewTypeStickyHeaderDelegateAdapter<androidx.recyclerview.widget.RecyclerView.ViewHolder, com.disney.wdpro.commons.adapter.RecyclerViewType>");
            ((k60.e) objE).onBindStickyHeaderViewHolder(viewHolder, stickyHeaderItem);
        }
    }

    public void onBindViewHolder(RecyclerView.f0 holder, int position) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        com.disney.wdpro.commons.adapter.g gVar = this.items.get(position);
        Object objE = this.delegateAdapters.e(gVar.getViewType());
        if (objE != null) {
            ((com.disney.wdpro.commons.adapter.c) objE).onBindViewHolder(holder, gVar);
        }
    }

    @Override // u80.g
    public RecyclerView.f0 onCreateViewHolder(ViewGroup parent, int viewType) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        Object objE = this.delegateAdapters.e(viewType);
        Intrinsics.checkNotNull(objE, "null cannot be cast to non-null type com.disney.wdpro.commons.adapter.DelegateAdapter<androidx.recyclerview.widget.RecyclerView.ViewHolder, com.disney.wdpro.commons.adapter.RecyclerViewType>");
        RecyclerView.f0 f0VarOnCreateViewHolder = ((com.disney.wdpro.commons.adapter.c) objE).onCreateViewHolder(parent);
        Intrinsics.checkNotNullExpressionValue(f0VarOnCreateViewHolder, "onCreateViewHolder(...)");
        return f0VarOnCreateViewHolder;
    }
}
