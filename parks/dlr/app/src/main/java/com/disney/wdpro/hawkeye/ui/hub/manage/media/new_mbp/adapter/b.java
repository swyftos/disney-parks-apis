package com.disney.wdpro.hawkeye.ui.hub.manage.media.new_mbp.adapter;

import androidx.recyclerview.widget.h;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\b\u001a\u00020\u00072\u0006\u0010\u0005\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\b\u0010\tJ\u001f\u0010\n\u001a\u00020\u00072\u0006\u0010\u0005\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\n\u0010\t¨\u0006\u000b"}, d2 = {"Lcom/disney/wdpro/hawkeye/ui/hub/manage/media/new_mbp/adapter/b;", "Landroidx/recyclerview/widget/h$f;", "Lcom/disney/wdpro/hawkeye/ui/hub/manage/media/new_mbp/adapter/a$a;", "<init>", "()V", "oldItem", "newItem", "", "b", "(Lcom/disney/wdpro/hawkeye/ui/hub/manage/media/new_mbp/adapter/a$a;Lcom/disney/wdpro/hawkeye/ui/hub/manage/media/new_mbp/adapter/a$a;)Z", "a", "hawkeye-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class b extends h.f<a.MagicBandPlusImageModel> {
    public static final int $stable = 8;

    @Inject
    public b() {
    }

    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public boolean areContentsTheSame(@NotNull a.MagicBandPlusImageModel oldItem, @NotNull a.MagicBandPlusImageModel newItem) {
        Intrinsics.checkNotNullParameter(oldItem, "oldItem");
        Intrinsics.checkNotNullParameter(newItem, "newItem");
        return Intrinsics.areEqual(oldItem, newItem);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public boolean areItemsTheSame(@NotNull a.MagicBandPlusImageModel oldItem, @NotNull a.MagicBandPlusImageModel newItem) {
        Intrinsics.checkNotNullParameter(oldItem, "oldItem");
        Intrinsics.checkNotNullParameter(newItem, "newItem");
        return Intrinsics.areEqual(oldItem.getVid(), newItem.getVid());
    }
}
