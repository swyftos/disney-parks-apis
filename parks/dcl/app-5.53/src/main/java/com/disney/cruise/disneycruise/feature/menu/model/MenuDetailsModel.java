package com.disney.cruise.disneycruise.feature.menu.model;

import com.couchbase.lite.internal.core.C4Constants;
import com.disney.cruise.disneycruise.model.DiningMenu;
import com.disney.id.android.Guest;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: MenuDetailsViewState.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/disney/cruise/disneycruise/feature/menu/model/MenuDetailsModel;", "Lcom/disney/cruise/disneycruise/feature/menu/model/MenuDetailsViewState;", Guest.DATA, "Lcom/disney/cruise/disneycruise/model/DiningMenu;", "<init>", "(Lcom/disney/cruise/disneycruise/model/DiningMenu;)V", "getData", "()Lcom/disney/cruise/disneycruise/model/DiningMenu;", "disney-dcl_release"}, k = 1, mv = {2, 1, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public final class MenuDetailsModel extends MenuDetailsViewState {
    private final DiningMenu data;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MenuDetailsModel(DiningMenu diningMenu) {
        super(null);
        Intrinsics.checkNotNullParameter(diningMenu, Guest.DATA);
        this.data = diningMenu;
    }

    public final DiningMenu getData() {
        return this.data;
    }
}
