package com.disney.wdpro.opp.dine.launcher.adapter;

import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.opp.dine.R;
import com.disney.wdpro.opp.dine.ui.model.MenuErrorRecyclerModel;
import com.disney.wdpro.support.accessibility.d;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
public class MenuErrorMessageAccessibilityDA implements com.disney.wdpro.commons.adapter.a<MenuErrorMessageDA.HeaderErrorMessageViewHolder, MenuErrorRecyclerModel> {
    public static com.disney.wdpro.support.recyclerview.a createDecorator(MenuErrorMessageDA.MenuErrorMessageActions menuErrorMessageActions) {
        return new com.disney.wdpro.support.recyclerview.a(new MenuErrorMessageDA(menuErrorMessageActions), new MenuErrorMessageAccessibilityDA());
    }

    public void onBindViewHolderAccessibility(MenuErrorMessageDA.HeaderErrorMessageViewHolder headerErrorMessageViewHolder, MenuErrorRecyclerModel menuErrorRecyclerModel) {
        d dVar = new d(((RecyclerView.g0) headerErrorMessageViewHolder).itemView.getContext());
        dVar.a(R.string.opp_dine_menu_error_button).k(R.string.accessibility_button_suffix);
        headerErrorMessageViewHolder.setContentDescriptionToButton(dVar.p());
    }
}
