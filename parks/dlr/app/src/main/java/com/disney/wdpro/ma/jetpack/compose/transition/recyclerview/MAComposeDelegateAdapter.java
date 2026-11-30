package com.disney.wdpro.ma.jetpack.compose.transition.recyclerview;

import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.commons.adapter.c;
import com.disney.wdpro.commons.adapter.g;
import com.disney.wdpro.ma.jetpack.compose.transition.recyclerview.MAComposeViewHolder;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.asn1.BERTags;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes6.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u0000\n\u0002\b\u0005\bf\u0018\u0000*\n\b\u0000\u0010\u0002*\u0004\u0018\u00010\u0001*\n\b\u0001\u0010\u0004*\u0004\u0018\u00010\u00032\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0005J\u0017\u0010\b\u001a\u00028\u00002\u0006\u0010\u0007\u001a\u00020\u0006H&¢\u0006\u0004\b\b\u0010\tJ\u001f\u0010\r\u001a\u00020\f2\u0006\u0010\n\u001a\u00028\u00002\u0006\u0010\u000b\u001a\u00028\u0001H&¢\u0006\u0004\b\r\u0010\u000eJ1\u0010\r\u001a\u00020\f2\u0006\u0010\n\u001a\u00028\u00002\u0006\u0010\u000b\u001a\u00028\u00012\u0010\u0010\u0011\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0010\u0018\u00010\u000fH\u0016¢\u0006\u0004\b\r\u0010\u0012J\u0017\u0010\u0013\u001a\u00020\f2\u0006\u0010\n\u001a\u00028\u0000H\u0016¢\u0006\u0004\b\u0013\u0010\u0014¨\u0006\u0015À\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/ma/jetpack/compose/transition/recyclerview/MAComposeDelegateAdapter;", "Lcom/disney/wdpro/ma/jetpack/compose/transition/recyclerview/MAComposeViewHolder;", "H", "Lcom/disney/wdpro/commons/adapter/g;", "T", "Lcom/disney/wdpro/commons/adapter/c;", "Landroid/view/ViewGroup;", "parent", "onCreateViewHolder", "(Landroid/view/ViewGroup;)Lcom/disney/wdpro/ma/jetpack/compose/transition/recyclerview/MAComposeViewHolder;", "holder", "item", "", "onBindViewHolder", "(Lcom/disney/wdpro/ma/jetpack/compose/transition/recyclerview/MAComposeViewHolder;Lcom/disney/wdpro/commons/adapter/g;)V", "", "", "payload", "(Lcom/disney/wdpro/ma/jetpack/compose/transition/recyclerview/MAComposeViewHolder;Lcom/disney/wdpro/commons/adapter/g;Ljava/util/List;)V", "onViewRecycled", "(Lcom/disney/wdpro/ma/jetpack/compose/transition/recyclerview/MAComposeViewHolder;)V", "ma-jetpack-compose-transition_release"}, k = BERTags.BOOLEAN, mv = {BERTags.INTEGER, BERTags.INTEGER, 0}, xi = 48)
public interface MAComposeDelegateAdapter<H extends MAComposeViewHolder, T extends g> extends c<H, T> {

    @Metadata(k = BERTags.BIT_STRING, mv = {BERTags.INTEGER, BERTags.INTEGER, 0}, xi = 48)
    public static final class DefaultImpls {
        @Deprecated
        public static <H extends MAComposeViewHolder, T extends g> void onBindViewHolder(@NotNull MAComposeDelegateAdapter<H, T> mAComposeDelegateAdapter, H h, T t, @Nullable List<? extends Object> list) {
            MAComposeDelegateAdapter.super.onBindViewHolder((MAComposeViewHolder) h, (g) t, list);
        }

        @Deprecated
        public static <H extends MAComposeViewHolder, T extends g> void onViewRecycled(@NotNull MAComposeDelegateAdapter<H, T> mAComposeDelegateAdapter, H h) {
            MAComposeDelegateAdapter.super.onViewRecycled(h);
        }
    }

    /* synthetic */ void onBindViewHolder(RecyclerView.g0 g0Var, g gVar);

    /* bridge */ /* synthetic */ default void onBindViewHolder(RecyclerView.g0 g0Var, g gVar, List list) {
        onBindViewHolder((MAComposeViewHolder) g0Var, gVar, (List<? extends Object>) list);
    }

    void onBindViewHolder(H holder, T item);

    /* synthetic */ RecyclerView.g0 onCreateViewHolder(ViewGroup viewGroup);

    /* JADX INFO: renamed from: onCreateViewHolder, reason: collision with other method in class */
    H m264onCreateViewHolder(@NotNull ViewGroup parent);

    default void onViewRecycled(H holder) {
        Intrinsics.checkNotNull(holder, "null cannot be cast to non-null type com.disney.wdpro.ma.jetpack.compose.transition.recyclerview.MAComposeViewHolder");
        holder.dispose();
    }

    default void onBindViewHolder(H holder, T item, @Nullable List<? extends Object> payload) {
        onBindViewHolder((MAComposeViewHolder) holder, (g) item);
    }
}
