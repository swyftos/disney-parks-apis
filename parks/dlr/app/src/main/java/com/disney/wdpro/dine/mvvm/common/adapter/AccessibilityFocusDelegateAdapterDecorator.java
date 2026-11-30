package com.disney.wdpro.dine.mvvm.common.adapter;

import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.RecyclerView.g0;
import com.disney.wdpro.commons.adapter.g;
import com.disney.wdpro.dine.mvvm.common.view.ext.ViewExtensionsKt;
import com.disney.wdpro.support.recyclerview.c;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u0000*\b\b\u0000\u0010\u0002*\u00020\u0001*\b\b\u0001\u0010\u0004*\u00020\u00032\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0005B-\u0012\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0006\u0012\u0010\b\u0002\u0010\n\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\b¢\u0006\u0004\b\u000b\u0010\fJ\u0019\u0010\u000f\u001a\u00028\u00002\b\u0010\u000e\u001a\u0004\u0018\u00010\rH\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001c\u0010\n\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010\u0011¨\u0006\u0012"}, d2 = {"Lcom/disney/wdpro/dine/mvvm/common/adapter/AccessibilityFocusDelegateAdapterDecorator;", "Landroidx/recyclerview/widget/RecyclerView$g0;", "VH", "Lcom/disney/wdpro/commons/adapter/g;", "T", "Lcom/disney/wdpro/support/recyclerview/c;", "Lcom/disney/wdpro/commons/adapter/c;", "delegateAdapter", "", "", "viewIdList", "<init>", "(Lcom/disney/wdpro/commons/adapter/c;Ljava/util/List;)V", "Landroid/view/ViewGroup;", "parent", "onCreateViewHolder", "(Landroid/view/ViewGroup;)Landroidx/recyclerview/widget/RecyclerView$g0;", "Ljava/util/List;", "dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nAccessibilityFocusDelegateAdapterDecorator.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AccessibilityFocusDelegateAdapterDecorator.kt\ncom/disney/wdpro/dine/mvvm/common/adapter/AccessibilityFocusDelegateAdapterDecorator\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,37:1\n1915#2,2:38\n*S KotlinDebug\n*F\n+ 1 AccessibilityFocusDelegateAdapterDecorator.kt\ncom/disney/wdpro/dine/mvvm/common/adapter/AccessibilityFocusDelegateAdapterDecorator\n*L\n31#1:38,2\n*E\n"})
public final class AccessibilityFocusDelegateAdapterDecorator<VH extends RecyclerView.g0, T extends g> extends c<VH, T> {

    @Nullable
    private final List<Integer> viewIdList;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AccessibilityFocusDelegateAdapterDecorator(@NotNull com.disney.wdpro.commons.adapter.c<VH, T> cVar, @Nullable List<Integer> list) {
        super(cVar);
        Intrinsics.checkNotNullParameter(cVar, "delegateAdapter");
        this.viewIdList = list;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public /* bridge */ /* synthetic */ void onBindViewHolder(RecyclerView.g0 g0Var, g gVar, List list) {
        super/*com.disney.wdpro.commons.adapter.c*/.onBindViewHolder(g0Var, gVar, list);
    }

    @NotNull
    public VH onCreateViewHolder(@Nullable ViewGroup parent) {
        VH vh = (VH) super.onCreateViewHolder(parent);
        View view = ((RecyclerView.g0) vh).itemView;
        Intrinsics.checkNotNullExpressionValue(view, "itemView");
        List<Integer> list = this.viewIdList;
        if (list == null) {
            ViewExtensionsKt.setAccessibilityDelegateActions(view, true, new Pair[0]);
        } else {
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                View viewFindViewById = view.findViewById(((Number) it.next()).intValue());
                if (viewFindViewById != null) {
                    ViewExtensionsKt.setAccessibilityDelegateActions(viewFindViewById, true, new Pair[0]);
                }
            }
        }
        Intrinsics.checkNotNull(vh);
        return vh;
    }

    public /* synthetic */ AccessibilityFocusDelegateAdapterDecorator(com.disney.wdpro.commons.adapter.c cVar, List list, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(cVar, (i & 2) != 0 ? null : list);
    }
}
