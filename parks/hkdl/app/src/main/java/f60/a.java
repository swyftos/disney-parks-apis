package f60;

import android.content.Context;
import android.view.ViewGroup;
import androidx.collection.m1;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.commons.adapter.g;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: hkdl-dex\classes9.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u001f\u0010\u000b\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u001f\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\r\u001a\u00020\u00022\u0006\u0010\u000e\u001a\u00020\tH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0012\u001a\u00020\tH\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u0017\u0010\u0014\u001a\u00020\t2\u0006\u0010\u000e\u001a\u00020\tH\u0016¢\u0006\u0004\b\u0014\u0010\u0015R.\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00170\u00168\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\b\u0018\u0010\u0019\u0012\u0004\b\u001e\u0010\u001f\u001a\u0004\b\u001a\u0010\u001b\"\u0004\b\u001c\u0010\u001dR\u001a\u0010\"\u001a\b\u0012\u0004\u0012\u00020!0 8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\"\u0010#¨\u0006$"}, d2 = {"Lf60/a;", "Landroidx/recyclerview/widget/RecyclerView$h;", "Landroidx/recyclerview/widget/RecyclerView$f0;", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "Landroid/view/ViewGroup;", "parent", "", "viewType", "onCreateViewHolder", "(Landroid/view/ViewGroup;I)Landroidx/recyclerview/widget/RecyclerView$f0;", "holder", "position", "", "onBindViewHolder", "(Landroidx/recyclerview/widget/RecyclerView$f0;I)V", "getItemCount", "()I", "getItemViewType", "(I)I", "", "Lcom/disney/wdpro/commons/adapter/g;", "items", "Ljava/util/List;", "getItems", "()Ljava/util/List;", "setItems", "(Ljava/util/List;)V", "getItems$annotations", "()V", "Landroidx/collection/m1;", "", "delegateAdapters", "Landroidx/collection/m1;", "recommender-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nPeekViewExpeditedAccessAdapter.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PeekViewExpeditedAccessAdapter.kt\ncom/disney/wdpro/recommender/ui/peek_views/PeekViewExpeditedAccessAdapter\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,113:1\n827#2:114\n855#2,2:115\n1869#2,2:117\n*S KotlinDebug\n*F\n+ 1 PeekViewExpeditedAccessAdapter.kt\ncom/disney/wdpro/recommender/ui/peek_views/PeekViewExpeditedAccessAdapter\n*L\n83#1:114\n83#1:115,2\n84#1:117,2\n*E\n"})
public final class a extends RecyclerView.h<RecyclerView.f0> {
    private final m1<Object> delegateAdapters;
    private List<g> items;

    public a(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.items = new ArrayList();
        this.delegateAdapters = new m1<>(0, 1, (DefaultConstructorMarker) null);
        Object applicationContext = context.getApplicationContext();
        Intrinsics.checkNotNull(applicationContext, "null cannot be cast to non-null type com.disney.wdpro.recommender.core.di.RecommenderComponentProvider");
        ((m40.b) applicationContext).a();
        throw null;
    }

    public int getItemCount() {
        return this.items.size();
    }

    public int getItemViewType(int position) {
        return this.items.get(position).getViewType();
    }

    public void onBindViewHolder(RecyclerView.f0 holder, int position) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        g gVar = this.items.get(position);
        Object objE = this.delegateAdapters.e(gVar.getViewType());
        if (objE != null) {
            ((com.disney.wdpro.commons.adapter.c) objE).onBindViewHolder(holder, gVar);
        }
    }

    public RecyclerView.f0 onCreateViewHolder(ViewGroup parent, int viewType) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        Object objE = this.delegateAdapters.e(viewType);
        Intrinsics.checkNotNull(objE, "null cannot be cast to non-null type com.disney.wdpro.commons.adapter.DelegateAdapter<androidx.recyclerview.widget.RecyclerView.ViewHolder, com.disney.wdpro.commons.adapter.RecyclerViewType>");
        RecyclerView.f0 f0VarOnCreateViewHolder = ((com.disney.wdpro.commons.adapter.c) objE).onCreateViewHolder(parent);
        Intrinsics.checkNotNullExpressionValue(f0VarOnCreateViewHolder, "onCreateViewHolder(...)");
        return f0VarOnCreateViewHolder;
    }
}
