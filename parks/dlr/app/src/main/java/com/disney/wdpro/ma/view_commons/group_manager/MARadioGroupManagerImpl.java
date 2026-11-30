package com.disney.wdpro.ma.view_commons.group_manager;

import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes19.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0010\u0002\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0002\b\u0002\u0018\u0000 \u00162\u00020\u0001:\u0001\u0016B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J%\u0010\b\u001a\u00020\t2\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00050\u00072\b\u0010\u000b\u001a\u0004\u0018\u00010\u0005H\u0016¢\u0006\u0002\u0010\fJ\u0010\u0010\r\u001a\u00020\t2\u0006\u0010\u000e\u001a\u00020\u0005H\u0016J\u0010\u0010\u000f\u001a\u00020\t2\u0006\u0010\u000e\u001a\u00020\u0005H\u0016J\u0010\u0010\u0010\u001a\u00020\t2\u0006\u0010\u000e\u001a\u00020\u0005H\u0016J\b\u0010\u0011\u001a\u00020\u0005H\u0016J\b\u0010\u0012\u001a\u00020\u0005H\u0016J\u0010\u0010\u0013\u001a\u00020\u00052\u0006\u0010\u000e\u001a\u00020\u0005H\u0016J\u0010\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u000e\u001a\u00020\u0005H\u0016R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0007X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0017"}, d2 = {"Lcom/disney/wdpro/ma/view_commons/group_manager/MARadioGroupManagerImpl;", "Lcom/disney/wdpro/ma/view_commons/group_manager/MARadioGroupManager;", "<init>", "()V", "checkedId", "", "idList", "", "addList", "", "ids", "idChecked", "(Ljava/util/List;Ljava/lang/Integer;)V", "add", "id", "remove", "setChecked", "getCheckedId", "getRadioButtonCount", "getRadioButtonPosition", "isChecked", "", "Companion", "ma-view-commons_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class MARadioGroupManagerImpl implements MARadioGroupManager {
    public static final int NO_RADIO_BUTTON_ID = -1;
    private int checkedId = -1;

    @NotNull
    private List<Integer> idList = CollectionsKt.emptyList();

    @Override // com.disney.wdpro.ma.view_commons.group_manager.MARadioGroupManager
    public void add(int id) {
        List<Integer> mutableList = CollectionsKt.toMutableList(this.idList);
        if (!mutableList.contains(Integer.valueOf(id))) {
            mutableList.add(Integer.valueOf(id));
        }
        this.idList = mutableList;
    }

    @Override // com.disney.wdpro.ma.view_commons.group_manager.MARadioGroupManager
    public void addList(@NotNull List<Integer> ids, @Nullable Integer idChecked) {
        int iIntValue;
        Intrinsics.checkNotNullParameter(ids, "ids");
        this.idList = ids;
        if (idChecked == null || !ids.contains(idChecked)) {
            iIntValue = !ids.isEmpty() ? ((Number) CollectionsKt.first(ids)).intValue() : -1;
        } else {
            iIntValue = idChecked.intValue();
        }
        this.checkedId = iIntValue;
    }

    @Override // com.disney.wdpro.ma.view_commons.group_manager.MARadioGroupManager
    public int getCheckedId() {
        return this.checkedId;
    }

    @Override // com.disney.wdpro.ma.view_commons.group_manager.MARadioGroupManager
    public int getRadioButtonCount() {
        return this.idList.size();
    }

    @Override // com.disney.wdpro.ma.view_commons.group_manager.MARadioGroupManager
    public int getRadioButtonPosition(int id) {
        return this.idList.indexOf(Integer.valueOf(id)) + 1;
    }

    @Override // com.disney.wdpro.ma.view_commons.group_manager.MARadioGroupManager
    public boolean isChecked(int id) {
        return id == this.checkedId;
    }

    @Override // com.disney.wdpro.ma.view_commons.group_manager.MARadioGroupManager
    public void remove(int id) {
        List<Integer> mutableList = CollectionsKt.toMutableList(this.idList);
        if (mutableList.contains(Integer.valueOf(id))) {
            mutableList.remove(Integer.valueOf(id));
        }
        this.idList = mutableList;
    }

    @Override // com.disney.wdpro.ma.view_commons.group_manager.MARadioGroupManager
    public void setChecked(int id) {
        this.checkedId = id;
    }
}
