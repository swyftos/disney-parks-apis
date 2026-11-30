package com.disney.wdpro.ma.jetpack.compose.transition.recyclerview;

import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.h;
import com.disney.wdpro.commons.adapter.c;
import com.disney.wdpro.ma.support.list_ui.adapter.MABaseDiffUtilAdapter;
import com.disney.wdpro.ma.support.list_ui.adapter.MADefaultDiffUtilItemCallback;
import com.disney.wdpro.ma.support.list_ui.adapter.model.MADiffUtilAdapterItem;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.internal.url._UrlKt;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010%\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\b'\u0018\u00002\u00020\u0001B3\u0012\u001a\u0010\u0005\u001a\u0016\u0012\u0004\u0012\u00020\u0003\u0012\f\u0012\n\u0012\u0002\b\u0003\u0012\u0002\b\u00030\u00040\u0002\u0012\u000e\b\u0002\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\u000e\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, d2 = {"Lcom/disney/wdpro/ma/jetpack/compose/transition/recyclerview/MAComposeBaseDiffUtilAdapter;", "Lcom/disney/wdpro/ma/support/list_ui/adapter/MABaseDiffUtilAdapter;", _UrlKt.FRAGMENT_ENCODE_SET, _UrlKt.FRAGMENT_ENCODE_SET, "Lcom/disney/wdpro/commons/adapter/c;", "delegateAdapterMap", "Landroidx/recyclerview/widget/h$f;", "Lcom/disney/wdpro/ma/support/list_ui/adapter/model/MADiffUtilAdapterItem;", "diffUtilItemCallback", "<init>", "(Ljava/util/Map;Landroidx/recyclerview/widget/h$f;)V", "Landroidx/recyclerview/widget/RecyclerView$g0;", "holder", _UrlKt.FRAGMENT_ENCODE_SET, "onViewRecycled", "(Landroidx/recyclerview/widget/RecyclerView$g0;)V", "ma-jetpack-compose-transition_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public abstract class MAComposeBaseDiffUtilAdapter extends MABaseDiffUtilAdapter {
    public static final int $stable = 8;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MAComposeBaseDiffUtilAdapter(@NotNull Map<Integer, c<?, ?>> map, @NotNull h.f<MADiffUtilAdapterItem> fVar) {
        super(map, fVar);
        Intrinsics.checkNotNullParameter(map, "delegateAdapterMap");
        Intrinsics.checkNotNullParameter(fVar, "diffUtilItemCallback");
    }

    public void onViewRecycled(@NotNull RecyclerView.g0 holder) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        if (holder instanceof MAComposeViewHolder) {
            ((MAComposeViewHolder) holder).dispose();
        }
    }

    public /* synthetic */ MAComposeBaseDiffUtilAdapter(Map map, h.f fVar, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(map, (i & 2) != 0 ? new MADefaultDiffUtilItemCallback() : fVar);
    }
}
