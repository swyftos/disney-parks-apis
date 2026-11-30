package com.disney.wdpro.photopasscommons.ext.ui.universaladapter;

import com.disney.wdpro.park.r;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes21.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0007\bf\u0018\u00002\u00020\u0001J\u001f\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u0002H&¢\u0006\u0004\b\u0006\u0010\u0007J\u001f\u0010\b\u001a\u00020\u00052\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u0002H&¢\u0006\u0004\b\b\u0010\u0007J\u0017\u0010\n\u001a\u00020\u00052\u0006\u0010\t\u001a\u00020\u0002H&¢\u0006\u0004\b\n\u0010\u000b¨\u0006\fÀ\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/photopasscommons/ext/ui/universaladapter/e;", "", "", r.DLR_ENTITY_TYPE_KEY, "uri", "", "onCellClicked", "(Ljava/lang/String;Ljava/lang/String;)V", "onCtaClicked", "navigateTo", "onCellRowClicked", "(Ljava/lang/String;)V", "photopasscommons_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public interface e {
    void onCellClicked(@NotNull String type, @NotNull String uri);

    void onCellRowClicked(@NotNull String navigateTo);

    void onCtaClicked(@NotNull String type, @NotNull String uri);
}
