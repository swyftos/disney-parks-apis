package com.disney.wdpro.dinecheckin.dine.adapter.da;

import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.commons.monitor.KotlinExtKt;
import com.disney.wdpro.dinecheckin.CheckInConstantsKt;
import java.util.HashMap;
import java.util.Map;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes33.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010%\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u0002\n\u0000\b\u0017\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0001\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J!\u0010\u000f\u001a\u0004\u0018\u0001H\u0010\"\b\b\u0000\u0010\u0010*\u00020\n2\b\b\u0001\u0010\u0011\u001a\u00020\u0005¢\u0006\u0002\u0010\u0012J\u0006\u0010\u0013\u001a\u00020\u0014R'\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\n0\t8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000b\u0010\f¨\u0006\u0015"}, d2 = {"Lcom/disney/wdpro/dinecheckin/dine/adapter/da/CacheViewHolder;", "Lcom/disney/wdpro/dinecheckin/dine/adapter/da/LayoutViewHolder;", "parent", "Landroid/view/ViewGroup;", "layoutResId", "", "<init>", "(Landroid/view/ViewGroup;I)V", "viewByIdMap", "", "Landroid/view/View;", "getViewByIdMap", "()Ljava/util/Map;", "viewByIdMap$delegate", "Lkotlin/Lazy;", "findCachedViewById", "T", CheckInConstantsKt.DEEP_LINK_PARAMETER_RESERVATION_ID, "(I)Landroid/view/View;", "clearFindViewByIdCache", "", "dinecheckin_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public class CacheViewHolder extends LayoutViewHolder {
    public static final int $stable = 8;

    /* JADX INFO: renamed from: viewByIdMap$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy viewByIdMap;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CacheViewHolder(@NotNull ViewGroup viewGroup, int i) {
        super(viewGroup, i);
        Intrinsics.checkNotNullParameter(viewGroup, "parent");
        this.viewByIdMap = KotlinExtKt.lazySingleThread(new Function0() { // from class: com.disney.wdpro.dinecheckin.dine.adapter.da.a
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
