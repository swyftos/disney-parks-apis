package com.disney.wdpro.dine.mvvm.common.view;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.dine.mvvm.common.view.ext.KotlinExtKt;
import java.util.HashMap;
import java.util.Map;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010%\n\u0002\b\u0006\b\u0016\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0001\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J#\u0010\u000b\u001a\u0004\u0018\u00018\u0000\"\b\b\u0000\u0010\t*\u00020\b2\b\b\u0001\u0010\n\u001a\u00020\u0004¢\u0006\u0004\b\u000b\u0010\fJ\r\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u000e\u0010\u000fR'\u0010\u0015\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\b0\u00108BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014¨\u0006\u0016"}, d2 = {"Lcom/disney/wdpro/dine/mvvm/common/view/CacheViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$g0;", "Landroid/view/ViewGroup;", "parent", "", "layoutResId", "<init>", "(Landroid/view/ViewGroup;I)V", "Landroid/view/View;", "T", "id", "findCachedViewById", "(I)Landroid/view/View;", "", "clearFindViewByIdCache", "()V", "", "viewByIdMap$delegate", "Lkotlin/Lazy;", "getViewByIdMap", "()Ljava/util/Map;", "viewByIdMap", "dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public class CacheViewHolder extends RecyclerView.g0 {

    /* JADX INFO: renamed from: viewByIdMap$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy viewByIdMap;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CacheViewHolder(@NotNull ViewGroup viewGroup, int i) {
        super(LayoutInflater.from(viewGroup.getContext()).inflate(i, viewGroup, false));
        Intrinsics.checkNotNullParameter(viewGroup, "parent");
        this.viewByIdMap = KotlinExtKt.lazySingleThread(new Function0() { // from class: com.disney.wdpro.dine.mvvm.common.view.a
            public final Object invoke() {
                return CacheViewHolder.viewByIdMap_delegate$lambda$0();
            }
        });
    }

    private final Map<Integer, View> getViewByIdMap() {
        return (Map) this.viewByIdMap.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final HashMap viewByIdMap_delegate$lambda$0() {
        return new HashMap();
    }

    public final void clearFindViewByIdCache() {
        getViewByIdMap().clear();
    }

    @Nullable
    public final <T extends View> T findCachedViewById(int id) {
        T t = (T) getViewByIdMap().get(Integer.valueOf(id));
        if (t != null) {
            return t;
        }
        T t2 = (T) ((RecyclerView.g0) this).itemView.findViewById(id);
        if (t2 != null) {
            getViewByIdMap().put(Integer.valueOf(id), t2);
        }
        return t2;
    }
}
