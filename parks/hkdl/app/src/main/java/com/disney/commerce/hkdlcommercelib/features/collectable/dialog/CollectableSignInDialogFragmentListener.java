package com.disney.commerce.hkdlcommercelib.features.collectable.dialog;

import com.couchbase.lite.internal.core.C4Constants;
import com.disney.commerce.hkdlcommercelib.features.collectable.model.CollectableListItem;
import kotlin.Metadata;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J\u0010\u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&¨\u0006\u0007À\u0006\u0003"}, d2 = {"Lcom/disney/commerce/hkdlcommercelib/features/collectable/dialog/CollectableSignInDialogFragmentListener;", C4Constants.LogDomain.DEFAULT, "signIn", C4Constants.LogDomain.DEFAULT, "section", "Lcom/disney/commerce/hkdlcommercelib/features/collectable/model/CollectableListItem;", "skip", "hkdl-commerce-lib_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public interface CollectableSignInDialogFragmentListener {
    void signIn(CollectableListItem section);

    void skip(CollectableListItem section);
}
