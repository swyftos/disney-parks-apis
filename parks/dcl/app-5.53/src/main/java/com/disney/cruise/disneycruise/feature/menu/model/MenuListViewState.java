package com.disney.cruise.disneycruise.feature.menu.model;

import com.couchbase.lite.internal.core.C4Constants;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: MenuListViewState.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0001\u0004B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0001\u0005¨\u0006\u0006"}, d2 = {"Lcom/disney/cruise/disneycruise/feature/menu/model/MenuListViewState;", "", "<init>", "()V", "MenuListModel", "Lcom/disney/cruise/disneycruise/feature/menu/model/MenuListViewState$MenuListModel;", "disney-dcl_release"}, k = 1, mv = {2, 1, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public abstract class MenuListViewState {
    public /* synthetic */ MenuListViewState(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    /* JADX INFO: compiled from: MenuListViewState.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u0015\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0004\b\u0005\u0010\u0006R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lcom/disney/cruise/disneycruise/feature/menu/model/MenuListViewState$MenuListModel;", "Lcom/disney/cruise/disneycruise/feature/menu/model/MenuListViewState;", "menus", "", "Lcom/disney/cruise/disneycruise/feature/menu/model/MenuListItem;", "<init>", "(Ljava/util/List;)V", "getMenus", "()Ljava/util/List;", "disney-dcl_release"}, k = 1, mv = {2, 1, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    public static final class MenuListModel extends MenuListViewState {
        private final List<MenuListItem> menus;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public MenuListModel(List<MenuListItem> list) {
            super(null);
            Intrinsics.checkNotNullParameter(list, "menus");
            this.menus = list;
        }

        public final List<MenuListItem> getMenus() {
            return this.menus;
        }
    }

    private MenuListViewState() {
    }
}
