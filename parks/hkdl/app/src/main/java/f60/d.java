package f60;

import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.commons.adapter.e;
import com.disney.wdpro.commons.adapter.g;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: hkdl-dex\classes9.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0017\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\r\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\tH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u001f\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\f\u001a\u00020\tH\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u001f\u0010\u0017\u001a\u00020\u000f2\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0016\u001a\u00020\tH\u0016¢\u0006\u0004\b\u0017\u0010\u0018R\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0019¨\u0006\u001a"}, d2 = {"Lf60/d;", "Lcom/disney/wdpro/commons/adapter/e;", "Lcom/disney/wdpro/commons/adapter/g;", "Lx40/e;", "recommenderThemer", "Lu50/c;", "submenuActions", "<init>", "(Lx40/e;Lu50/c;)V", "", "getItemCount", "()I", "position", "getItemViewType", "(I)I", "Landroidx/recyclerview/widget/RecyclerView$f0;", "holder", "", "onBindViewHolder", "(Landroidx/recyclerview/widget/RecyclerView$f0;I)V", "Landroid/view/ViewGroup;", "parent", "viewType", "onCreateViewHolder", "(Landroid/view/ViewGroup;I)Landroidx/recyclerview/widget/RecyclerView$f0;", "Lu50/c;", "recommender-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nPeekViewSubMenuAdapter.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PeekViewSubMenuAdapter.kt\ncom/disney/wdpro/recommender/ui/peek_views/PeekViewSubMenuAdapter\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,301:1\n1869#2,2:302\n1563#2:304\n1634#2,3:305\n1563#2:308\n1634#2,3:309\n*S KotlinDebug\n*F\n+ 1 PeekViewSubMenuAdapter.kt\ncom/disney/wdpro/recommender/ui/peek_views/PeekViewSubMenuAdapter\n*L\n156#1:302,2\n216#1:304\n216#1:305,3\n232#1:308\n232#1:309,3\n*E\n"})
public final class d extends e<g> {
    private final u50.c submenuActions;

    public d(x40.e eVar, u50.c cVar) {
        Intrinsics.checkNotNullParameter(eVar, "recommenderThemer");
        Intrinsics.checkNotNullParameter(cVar, "submenuActions");
        this.submenuActions = cVar;
        new c60.a();
        x40.d dVar = x40.d.BackgroundBackgroundImageUrl;
        throw null;
    }

    public int getItemCount() {
        return ((e) this).items.size();
    }

    public int getItemViewType(int position) {
        return ((g) ((e) this).items.get(position)).getViewType();
    }

    public void onBindViewHolder(RecyclerView.f0 holder, int position) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        g gVar = (g) ((e) this).items.get(position);
        com.disney.wdpro.commons.adapter.c cVar = (com.disney.wdpro.commons.adapter.c) ((e) this).delegateAdapters.e(gVar.getViewType());
        if (cVar != null) {
            cVar.onBindViewHolder(holder, gVar);
        }
    }

    public RecyclerView.f0 onCreateViewHolder(ViewGroup parent, int viewType) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        Object objE = ((e) this).delegateAdapters.e(viewType);
        Intrinsics.checkNotNull(objE, "null cannot be cast to non-null type com.disney.wdpro.commons.adapter.DelegateAdapter<androidx.recyclerview.widget.RecyclerView.ViewHolder, com.disney.wdpro.commons.adapter.RecyclerViewType>");
        RecyclerView.f0 f0VarOnCreateViewHolder = ((com.disney.wdpro.commons.adapter.c) objE).onCreateViewHolder(parent);
        Intrinsics.checkNotNullExpressionValue(f0VarOnCreateViewHolder, "onCreateViewHolder(...)");
        return f0VarOnCreateViewHolder;
    }
}
