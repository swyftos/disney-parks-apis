package com.disney.wdpro.profile_ui.avatar_selector.presentation.view;

import com.disney.wdpro.profile_ui.model.Character;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes22.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J \u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u0007H&ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\tÀ\u0006\u0001"}, d2 = {"Lcom/disney/wdpro/profile_ui/avatar_selector/presentation/view/OnItemClickListener;", "", "onItemClick", "", "character", "Lcom/disney/wdpro/profile_ui/model/Character;", "categoryPosition", "", "characterPosition", "profile-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public interface OnItemClickListener {
    void onItemClick(@NotNull Character character, int categoryPosition, int characterPosition);
}
