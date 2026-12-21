package com.go.disney.disneycruise.onboard.content.feature.deckplans.ui.adapter;

import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentStatePagerAdapter;
import com.go.disney.disneycruise.data.content.model.ShipDeck;
import com.go.disney.disneycruise.onboard.content.feature.deckplans.ui.DeckImageFragment;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
public class DeckPlansPagerAdapter extends FragmentStatePagerAdapter {
    private List<ShipDeck> shipDeckList;

    public DeckPlansPagerAdapter(FragmentManager fm) {
        super(fm, 1);
        this.shipDeckList = new ArrayList();
    }

    public void setShipDeckList(List<ShipDeck> shipDeckList) {
        this.shipDeckList = shipDeckList;
        notifyDataSetChanged();
    }

    public CharSequence getPageTitle(int position) {
        return String.valueOf(this.shipDeckList.get(position).getNumber());
    }

    public Fragment getItem(int position) {
        return DeckImageFragment.newInstance(this.shipDeckList.get(position));
    }

    public int getCount() {
        return this.shipDeckList.size();
    }
}
