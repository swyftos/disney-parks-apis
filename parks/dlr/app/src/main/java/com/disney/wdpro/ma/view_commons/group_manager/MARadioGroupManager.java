package com.disney.wdpro.ma.view_commons.group_manager;

import java.util.List;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes19.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0010\b\n\u0002\b\n\n\u0002\u0010\u000b\n\u0000\bf\u0018\u00002\u00020\u0001J'\u0010\u0002\u001a\u00020\u00032\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006H&¢\u0006\u0002\u0010\bJ\u0010\u0010\t\u001a\u00020\u00032\u0006\u0010\n\u001a\u00020\u0006H&J\u0010\u0010\u000b\u001a\u00020\u00032\u0006\u0010\n\u001a\u00020\u0006H&J\u0010\u0010\f\u001a\u00020\u00032\u0006\u0010\n\u001a\u00020\u0006H&J\b\u0010\r\u001a\u00020\u0006H&J\b\u0010\u000e\u001a\u00020\u0006H&J\u0010\u0010\u000f\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\u0006H&J\u0010\u0010\u0010\u001a\u00020\u00112\u0006\u0010\n\u001a\u00020\u0006H&¨\u0006\u0012À\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/ma/view_commons/group_manager/MARadioGroupManager;", "", "addList", "", "ids", "", "", "idChecked", "(Ljava/util/List;Ljava/lang/Integer;)V", "add", "id", "remove", "setChecked", "getCheckedId", "getRadioButtonCount", "getRadioButtonPosition", "isChecked", "", "ma-view-commons_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public interface MARadioGroupManager {

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class DefaultImpls {
    }

    static /* synthetic */ void addList$default(MARadioGroupManager mARadioGroupManager, List list, Integer num, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: addList");
        }
        if ((i & 2) != 0) {
            num = null;
        }
        mARadioGroupManager.addList(list, num);
    }

    void add(int id);

    void addList(@NotNull List<Integer> ids, @Nullable Integer idChecked);

    int getCheckedId();

    int getRadioButtonCount();

    int getRadioButtonPosition(int id);

    boolean isChecked(int id);

    void remove(int id);

    void setChecked(int id);
}
