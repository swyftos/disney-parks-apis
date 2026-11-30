package t50;

import android.content.Context;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.commons.adapter.c;
import com.google.common.collect.u0;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import r40.d;
import u50.g;
import w40.f;
import x40.e;

/* JADX INFO: loaded from: hkdl-dex\classes9.dex */
@Metadata(d1 = {"\u0000\u0088\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010!\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002B?\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0006\u0010\f\u001a\u00020\u000b\u0012\u0006\u0010\u000e\u001a\u00020\r\u0012\u0006\u0010\u0010\u001a\u00020\u000f¢\u0006\u0004\b\u0011\u0010\u0012J\u0015\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00020\u0013H\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\u001b\u0010\u001a\u001a\u00020\u00192\f\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00170\u0016¢\u0006\u0004\b\u001a\u0010\u001bJ\u0013\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u001c0\u0016¢\u0006\u0004\b\u001d\u0010\u0015J\u000f\u0010\u001f\u001a\u00020\u001eH\u0016¢\u0006\u0004\b\u001f\u0010 J\u0017\u0010\"\u001a\u00020\u001e2\u0006\u0010!\u001a\u00020\u001eH\u0016¢\u0006\u0004\b\"\u0010#J\u001f\u0010&\u001a\u00020\u00192\u0006\u0010%\u001a\u00020$2\u0006\u0010!\u001a\u00020\u001eH\u0016¢\u0006\u0004\b&\u0010'J\u001f\u0010+\u001a\u00020$2\u0006\u0010)\u001a\u00020(2\u0006\u0010*\u001a\u00020\u001eH\u0016¢\u0006\u0004\b+\u0010,J\u0017\u0010/\u001a\u00020\u00192\u0006\u0010.\u001a\u00020-H\u0016¢\u0006\u0004\b/\u00100R\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u00101R\u0014\u0010\f\u001a\u00020\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u00102R\u0014\u0010\u0010\u001a\u00020\u000f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u00103R\u001c\u00105\u001a\b\u0012\u0004\u0012\u0002040\u00138\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b5\u00106R\u001c\u00107\u001a\b\u0012\u0004\u0012\u0002040\u00138\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b7\u00106R\u001c\u00108\u001a\b\u0012\u0004\u0012\u00020\u00020\u00138\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b8\u00106R\"\u00109\u001a\u00020\u001e8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b9\u0010:\u001a\u0004\b;\u0010 \"\u0004\b<\u0010=R\"\u0010>\u001a\u00020\u001e8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b>\u0010:\u001a\u0004\b?\u0010 \"\u0004\b@\u0010=R\"\u0010B\u001a\u00020A8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\bB\u0010C\u001a\u0004\bD\u0010E\"\u0004\bF\u0010G¨\u0006H"}, d2 = {"Lt50/a;", "Lm50/a;", "", "Landroid/content/Context;", "context", "Lw40/f;", "prePlanningType", "Lu50/g;", "tabMenuGridCategoryAdapterActions", "Lx40/e;", "recommenderThemer", "Lz40/a;", "viewModel", "Lu50/e;", "menuClickListener", "Lr40/d;", "actions", "<init>", "(Landroid/content/Context;Lw40/f;Lu50/g;Lx40/e;Lz40/a;Lu50/e;Lr40/d;)V", "", "L", "()Ljava/util/List;", "", "", "savedInterests", "", "N", "(Ljava/util/List;)V", "Lc40/b;", "J", "", "getItemCount", "()I", "position", "getItemViewType", "(I)I", "Landroidx/recyclerview/widget/RecyclerView$f0;", "holder", "onBindViewHolder", "(Landroidx/recyclerview/widget/RecyclerView$f0;I)V", "Landroid/view/ViewGroup;", "parent", "viewType", "onCreateViewHolder", "(Landroid/view/ViewGroup;I)Landroidx/recyclerview/widget/RecyclerView$f0;", "Landroidx/recyclerview/widget/RecyclerView;", "recyclerView", "onAttachedToRecyclerView", "(Landroidx/recyclerview/widget/RecyclerView;)V", "Lw40/f;", "Lz40/a;", "Lr40/d;", "Lt50/b;", "selectedInterestsList", "Ljava/util/List;", "availableInterestsList", "headers", "currentPosition", "I", "getCurrentPosition", "setCurrentPosition", "(I)V", "tabsMenuAdapterPosition", "M", "setTabsMenuAdapterPosition", "Ls40/a;", "facilityManager", "Ls40/a;", "K", "()Ls40/a;", "setFacilityManager", "(Ls40/a;)V", "recommender-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nInterestsAdapter.kt\nKotlin\n*S Kotlin\n*F\n+ 1 InterestsAdapter.kt\ncom/disney/wdpro/recommender/ui/interests/InterestsAdapter\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,246:1\n1869#2:247\n1869#2,2:248\n1870#2:250\n774#2:251\n865#2,2:252\n1563#2:254\n1634#2,3:255\n1869#2,2:258\n1056#2:260\n1869#2:261\n1878#2,2:262\n230#2,2:264\n1880#2:266\n1870#2:267\n1056#2:268\n1878#2,3:269\n*S KotlinDebug\n*F\n+ 1 InterestsAdapter.kt\ncom/disney/wdpro/recommender/ui/interests/InterestsAdapter\n*L\n93#1:247\n94#1:248,2\n93#1:250\n114#1:251\n114#1:252,2\n114#1:254\n114#1:255,3\n117#1:258,2\n140#1:260\n145#1:261\n156#1:262,2\n157#1:264,2\n156#1:266\n145#1:267\n179#1:268\n183#1:269,3\n*E\n"})
public final class a extends m50.a {
    private final d actions;
    private List<b> availableInterestsList;
    private int currentPosition;
    private List<Object> headers;
    private final f prePlanningType;
    private List<b> selectedInterestsList;
    private int tabsMenuAdapterPosition;
    private final z40.a viewModel;

    public a(Context context, f fVar, g gVar, e eVar, z40.a aVar, u50.e eVar2, d dVar) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(fVar, "prePlanningType");
        Intrinsics.checkNotNullParameter(gVar, "tabMenuGridCategoryAdapterActions");
        Intrinsics.checkNotNullParameter(eVar, "recommenderThemer");
        Intrinsics.checkNotNullParameter(aVar, "viewModel");
        Intrinsics.checkNotNullParameter(eVar2, "menuClickListener");
        Intrinsics.checkNotNullParameter(dVar, "actions");
        this.prePlanningType = fVar;
        this.viewModel = aVar;
        this.actions = dVar;
        this.selectedInterestsList = new ArrayList();
        this.availableInterestsList = new ArrayList();
        this.headers = new ArrayList();
        this.currentPosition = -1;
        this.tabsMenuAdapterPosition = -1;
        Object applicationContext = context.getApplicationContext();
        Intrinsics.checkNotNull(applicationContext, "null cannot be cast to non-null type com.disney.wdpro.recommender.core.di.RecommenderComponentProvider");
        ((m40.b) applicationContext).a();
        throw null;
    }

    public final List<c40.b> J() {
        throw null;
    }

    public final s40.a K() {
        Intrinsics.throwUninitializedPropertyAccessException("facilityManager");
        return null;
    }

    public List<Object> L() {
        ArrayList arrayListH = u0.h();
        Iterator<b> it = this.selectedInterestsList.iterator();
        while (it.hasNext()) {
            arrayListH.add(it.next().getMenuItemData());
        }
        Intrinsics.checkNotNull(arrayListH);
        return CollectionsKt.toMutableList(arrayListH);
    }

    /* JADX INFO: renamed from: M, reason: from getter */
    public final int getTabsMenuAdapterPosition() {
        return this.tabsMenuAdapterPosition;
    }

    public final void N(List<String> savedInterests) {
        Intrinsics.checkNotNullParameter(savedInterests, "savedInterests");
        this.selectedInterestsList.clear();
        new ArrayList();
        this.availableInterestsList.clear();
        K();
        throw null;
    }

    public int getItemCount() {
        return getItems().size();
    }

    public int getItemViewType(int position) {
        return getItems().get(position).getViewType();
    }

    @Override // m50.a
    public void onAttachedToRecyclerView(RecyclerView recyclerView) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        super.onAttachedToRecyclerView(recyclerView);
        I(recyclerView);
    }

    public void onBindViewHolder(RecyclerView.f0 holder, int position) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        com.disney.wdpro.commons.adapter.g gVar = getItems().get(position);
        Object objE = getDelegateAdapters().e(gVar.getViewType());
        if (objE != null) {
            ((c) objE).onBindViewHolder(holder, gVar);
        }
    }

    public RecyclerView.f0 onCreateViewHolder(ViewGroup parent, int viewType) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        Object objE = getDelegateAdapters().e(viewType);
        Intrinsics.checkNotNull(objE, "null cannot be cast to non-null type com.disney.wdpro.commons.adapter.DelegateAdapter<androidx.recyclerview.widget.RecyclerView.ViewHolder, com.disney.wdpro.commons.adapter.RecyclerViewType>");
        RecyclerView.f0 f0VarOnCreateViewHolder = ((c) objE).onCreateViewHolder(parent);
        Intrinsics.checkNotNullExpressionValue(f0VarOnCreateViewHolder, "onCreateViewHolder(...)");
        return f0VarOnCreateViewHolder;
    }
}
