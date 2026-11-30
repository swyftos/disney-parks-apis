package com.disney.hkdlcore.views.interfaces;

import android.view.LayoutInflater;
import com.couchbase.lite.internal.core.C4Constants;
import kotlin.Metadata;
import s9.a;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\t\bf\u0018\u0000*\b\b\u0000\u0010\u0002*\u00020\u00012\u00020\u0003J\u0017\u0010\u0006\u001a\u00028\u00002\u0006\u0010\u0005\u001a\u00020\u0004H&¢\u0006\u0004\b\u0006\u0010\u0007R\u001c\u0010\f\u001a\u00028\u00008&@&X¦\u000e¢\u0006\f\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000b¨\u0006\rÀ\u0006\u0003"}, d2 = {"Lcom/disney/hkdlcore/views/interfaces/ViewBindingOwner;", "Ls9/a;", "Binding", C4Constants.LogDomain.DEFAULT, "Landroid/view/LayoutInflater;", "layoutInflater", "createViewBinding", "(Landroid/view/LayoutInflater;)Ls9/a;", "getBinding", "()Ls9/a;", "setBinding", "(Ls9/a;)V", "binding", "hkdl-core-lib_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public interface ViewBindingOwner<Binding extends a> {
    Binding createViewBinding(LayoutInflater layoutInflater);

    Binding getBinding();

    void setBinding(Binding binding);
}
