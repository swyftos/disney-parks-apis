package com.disney.cruise.disneycruise.viewmodels;

import androidx.lifecycle.ViewModel;
import com.couchbase.lite.internal.core.C4Constants;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: ShipSelectionViewModel.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\t\b\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0018\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u00052\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¨\u0006\b"}, d2 = {"Lcom/disney/cruise/disneycruise/viewmodels/ShipSelectionViewModel;", "Landroidx/lifecycle/ViewModel;", "<init>", "()V", "parseSSIDList", "", "", "ssidList", "disney-dcl_release"}, k = 1, mv = {2, 1, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public final class ShipSelectionViewModel extends ViewModel {
    @Inject
    public ShipSelectionViewModel() {
    }

    public final List<String> parseSSIDList(String ssidList) {
        if (ssidList != null && ssidList.length() != 0) {
            return StringsKt.split$default(ssidList, new String[]{"|"}, false, 0, 6, (Object) null);
        }
        return CollectionsKt.listOf("");
    }
}
