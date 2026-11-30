package com.disney.wdpro.dine.mvvm.modify.party.navigator;

import com.disney.wdpro.family_and_friends_ui.model.UIPerson;
import com.disney.wdpro.service.model.dining.DiningItem;
import java.util.List;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\u001a\u0010\u0002\u001a\u00020\u00032\u0010\u0010\u0004\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0006\u0018\u00010\u0005H&J\u0010\u0010\u0007\u001a\u00020\u00032\u0006\u0010\b\u001a\u00020\tH&¨\u0006\nÀ\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/dine/mvvm/modify/party/navigator/UpdatePartyNavigator;", "", "toAddNewGuest", "", "friends", "", "Lcom/disney/wdpro/family_and_friends_ui/model/UIPerson;", "dismiss", "diningItem", "Lcom/disney/wdpro/service/model/dining/DiningItem;", "dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public interface UpdatePartyNavigator {
    void dismiss(@NotNull DiningItem diningItem);

    void toAddNewGuest(@Nullable List<? extends UIPerson> friends);
}
