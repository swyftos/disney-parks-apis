package com.disney.hkdlcore.views.bases;

import androidx.recyclerview.widget.RecyclerView;
import com.couchbase.lite.internal.core.C4Constants;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0006\u001a\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lcom/disney/hkdlcore/views/bases/HKDLViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$f0;", "Ls9/a;", "binding", "<init>", "(Ls9/a;)V", "Ls9/a;", "getBinding", "()Ls9/a;", "hkdl-core-lib_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public final class HKDLViewHolder extends RecyclerView.f0 {
    public static final int $stable = 8;
    private final s9.a binding;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HKDLViewHolder(s9.a aVar) {
        super(aVar.getRoot());
        Intrinsics.checkNotNullParameter(aVar, "binding");
        this.binding = aVar;
    }

    public final s9.a getBinding() {
        return this.binding;
    }
}
