package com.disney.wdpro.photopasscommons.ext.ui.universaladapter;

import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes21.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0005\u0010\u0006J\u001f\u0010\n\u001a\u00020\t2\u0006\u0010\u0007\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u0004H&¢\u0006\u0004\b\n\u0010\u000b¨\u0006\fÀ\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/photopasscommons/ext/ui/universaladapter/b;", "", "Lcom/disney/wdpro/photopasscommons/ext/ui/universaladapter/j;", "item", "", "getCellTypeItemCount", "(Lcom/disney/wdpro/photopasscommons/ext/ui/universaladapter/j;)I", "cellType", "position", "", "isCellTypeAtPosition", "(II)Z", "photopasscommons_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public interface b {
    int getCellTypeItemCount(@NotNull j item);

    boolean isCellTypeAtPosition(int cellType, int position);
}
