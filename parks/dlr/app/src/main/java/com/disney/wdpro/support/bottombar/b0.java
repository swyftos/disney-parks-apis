package com.disney.wdpro.support.bottombar;

import android.view.View;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes26.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001J\u0015\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H&¢\u0006\u0004\b\u0004\u0010\u0005J\u0015\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H\u0016¢\u0006\u0004\b\u0006\u0010\u0005¨\u0006\u0007À\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/support/bottombar/b0;", "", "", "Landroid/view/View;", "getInsetTargetViews", "()Ljava/util/List;", "getInsetMarginViews", "disney-support-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public interface b0 {
    @NotNull
    default List<View> getInsetMarginViews() {
        return CollectionsKt.emptyList();
    }

    @NotNull
    List<View> getInsetTargetViews();
}
