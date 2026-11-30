package com.disney.wdpro.photopasscommons.ext.ui.universaladapter;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes21.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\"\u001d\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u00008\u0006¢\u0006\f\n\u0004\b\u0002\u0010\u0003\u001a\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Landroidx/recyclerview/widget/h$f;", "Lcom/disney/wdpro/photopasscommons/ext/ui/universaladapter/j;", "BASE_DIFF_CALLBACK", "Landroidx/recyclerview/widget/h$f;", "a", "()Landroidx/recyclerview/widget/h$f;", "photopasscommons_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
public final class g {

    @NotNull
    private static final androidx.recyclerview.widget.h.f<j> BASE_DIFF_CALLBACK = new a();

    @Metadata(d1 = {"\u0000\u0019\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001J\u001f\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0006\u0010\u0007J\u001f\u0010\b\u001a\u00020\u00052\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\b\u0010\u0007¨\u0006\t"}, d2 = {"com/disney/wdpro/photopasscommons/ext/ui/universaladapter/g$a", "Landroidx/recyclerview/widget/h$f;", "Lcom/disney/wdpro/photopasscommons/ext/ui/universaladapter/j;", "oldItem", "newItem", "", "b", "(Lcom/disney/wdpro/photopasscommons/ext/ui/universaladapter/j;Lcom/disney/wdpro/photopasscommons/ext/ui/universaladapter/j;)Z", "a", "photopasscommons_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class a extends androidx.recyclerview.widget.h.f<j> {
        a() {
        }

        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public boolean areContentsTheSame(j oldItem, j newItem) {
            Intrinsics.checkNotNullParameter(oldItem, "oldItem");
            Intrinsics.checkNotNullParameter(newItem, "newItem");
            return Intrinsics.areEqual(oldItem, newItem);
        }

        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public boolean areItemsTheSame(j oldItem, j newItem) {
            Intrinsics.checkNotNullParameter(oldItem, "oldItem");
            Intrinsics.checkNotNullParameter(newItem, "newItem");
            return Intrinsics.areEqual(oldItem, newItem);
        }
    }

    @NotNull
    public static final androidx.recyclerview.widget.h.f<j> a() {
        return BASE_DIFF_CALLBACK;
    }
}
