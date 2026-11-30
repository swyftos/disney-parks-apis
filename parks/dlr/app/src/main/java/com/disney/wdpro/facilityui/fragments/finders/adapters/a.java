package com.disney.wdpro.facilityui.fragments.finders.adapters;

import android.content.Context;
import android.text.TextUtils;
import android.util.SparseArray;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.facility.model.Character;
import com.disney.wdpro.facilityui.adapters.f;
import com.disney.wdpro.facilityui.business.u;
import com.disney.wdpro.facilityui.n2;
import com.disney.wdpro.support.util.o;
import com.google.common.base.y;
import com.google.common.collect.m;
import com.h6ah4i.android.widget.advrecyclerview.expandable.RecyclerViewExpandableItemManager;
import com.squareup.picasso.v;
import java.util.List;
import lo.d;
import lo.e;
import ro.w;
import ro.x;
import ro.z;

/* JADX INFO: loaded from: dlr-dex\classes35.dex */
public class a implements lo.b<Character, x> {
    private final w characterFacilityType;
    private List<Character> characterKeys;
    private m<String, x> characters;
    private final SparseArray<Boolean> expandCache = new SparseArray<>();
    private final RecyclerViewExpandableItemManager expandableItemManager;
    private final u facilityLocationRule;
    private final e onExpandListener;
    private final List<z> themeParks;

    /* JADX INFO: renamed from: com.disney.wdpro.facilityui.fragments.finders.adapters.a$a, reason: collision with other inner class name */
    class C0011a implements com.squareup.picasso.e {
        final /* synthetic */ d val$holder;

        C0011a(d dVar) {
            this.val$holder = dVar;
        }

        public void onError(Exception exc) {
        }

        public void onSuccess() {
            this.val$holder.defaultImage.setVisibility(8);
            this.val$holder.image.setVisibility(0);
        }
    }

    public a(e eVar, w wVar, List<z> list, u uVar, RecyclerViewExpandableItemManager recyclerViewExpandableItemManager) {
        this.onExpandListener = eVar;
        this.characterFacilityType = wVar;
        this.themeParks = list;
        this.facilityLocationRule = uVar;
        this.expandableItemManager = recyclerViewExpandableItemManager;
    }

    private void g() {
        for (int i = 0; i < this.characterKeys.size(); i++) {
            int iJ = RecyclerViewExpandableItemManager.j(i);
            if (!h(this.characterKeys.get(i))) {
                this.expandableItemManager.b(iJ);
            }
        }
    }

    private boolean h(Character character) {
        return character != null && this.characters.get(character.getCharacterId()).size() > 1;
    }

    private void i(boolean z, int i, x xVar) {
        e eVar = this.onExpandListener;
        if (eVar != null) {
            eVar.h(z, i, xVar);
        }
    }

    private void j(Character character, d dVar, int i) {
        k(character, dVar, i, false);
    }

    private void k(Character character, d dVar, int i, boolean z) {
        Context context = ((RecyclerView.g0) dVar).itemView.getContext();
        com.disney.wdpro.support.accessibility.d dVarM = new com.disney.wdpro.support.accessibility.d(context).m(character.getName());
        if (h(character)) {
            dVarM.m(com.disney.wdpro.commons.utils.m.a(context.getString(z ? n2.character_list_item_expanded : n2.character_list_item_collapsed)));
        } else {
            dVarM.m(dVar.location.getText().toString());
        }
        dVarM.m(com.disney.wdpro.commons.utils.m.e(context.getString(n2.finder_list_adapter_position_in_list), new Object[]{Integer.valueOf(i + 1), Integer.valueOf(this.characterKeys.size())})).k(n2.accessibility_button_suffix);
        ((RecyclerView.g0) dVar).itemView.setContentDescription(dVarM.toString());
    }

    private void l(RecyclerView.g0 g0Var, Character character, int i) {
        Context context = g0Var.itemView.getContext();
        List list = this.characters.get(character.getCharacterId());
        g0Var.itemView.setContentDescription(new com.disney.wdpro.support.accessibility.d(context).m(character.getName()).m(com.disney.wdpro.commons.utils.m.a(context.getString(n2.accessibility_location))).f(com.disney.wdpro.commons.utils.m.e(context.getString(n2.finder_list_adapter_position_in_list), new Object[]{Integer.valueOf(i + 1), Integer.valueOf(list.size())})).m(((ro.d) list.get(i)).b()).k(n2.accessibility_button_suffix).toString());
    }

    private void m(Character character, d dVar) {
        if (h(character)) {
            dVar.location.setVisibility(8);
            dVar.diamond.setVisibility(0);
            dVar.waitTime.setVisibility(8);
            dVar.finderItem = null;
            return;
        }
        dVar.diamond.clearAnimation();
        dVar.diamond.setVisibility(8);
        List list = this.characters.get(character.getCharacterId());
        if (list == null || list.isEmpty()) {
            return;
        }
        x xVar = (x) list.get(0);
        dVar.finderItem = xVar;
        String strA = this.facilityLocationRule.a((ro.d) xVar);
        dVar.location.setVisibility(0);
        dVar.location.setText(strA);
    }

    @Override // lo.b
    public void a(d dVar, int i, int i2) {
        Character character = this.characterKeys.get(i);
        dVar.defaultImage.setVisibility(0);
        dVar.image.setVisibility(8);
        dVar.defaultImage.setText(o.b(character.getIcon(), ro.d.DEFAULT_HEX_ICON));
        v.h().l(y.b(character.getThumbnailUrl()) ? null : character.getThumbnailUrl()).k(dVar.image, new C0011a(dVar));
        com.disney.wdpro.facilityui.adapters.d.r(dVar.title, character.getName());
        dVar.waitTime.setVisibility(8);
        m(character, dVar);
        j(character, dVar, i);
    }

    @Override // lo.b
    public int b(int i) {
        List<Character> list = this.characterKeys;
        if (list == null || this.characters == null) {
            return 0;
        }
        Character character = list.get(i);
        if (this.characters.get(character.getCharacterId()) == null) {
            return 0;
        }
        return this.characters.get(character.getCharacterId()).size();
    }

    @Override // lo.b
    public void c(List<Character> list, m<String, x> mVar) {
        this.characters = mVar;
        this.characterKeys = list;
        this.expandCache.clear();
        g();
    }

    @Override // lo.b
    public void d(d dVar, boolean z, int i) {
        Character character = this.characterKeys.get(i);
        if (h(character)) {
            boolean zBooleanValue = this.expandCache.get(i, Boolean.FALSE).booleanValue();
            if (!(zBooleanValue && z) && (zBooleanValue || z)) {
                dVar.c(z, true);
                this.onExpandListener.f(((RecyclerView.g0) dVar).itemView, zBooleanValue, i, character.getCharacterId());
            } else {
                dVar.c(z, false);
            }
            this.expandCache.put(i, Boolean.valueOf(z));
            i(z, i, new ro.d(character, null, null, this.characterFacilityType));
            k(character, dVar, i, z);
        }
    }

    @Override // lo.b
    public boolean e(d dVar, int i, boolean z) {
        return h(this.characterKeys.get(i));
    }

    @Override // lo.b
    public void f(f fVar, int i, int i2, int i3) {
        Character character = this.characterKeys.get(i);
        ro.d dVar = (ro.d) this.characters.get(character.getCharacterId()).get(i2);
        String strA = this.facilityLocationRule.a(dVar);
        fVar.image.setVisibility(8);
        fVar.defaultImage.setVisibility(0);
        TextView textView = fVar.defaultImage;
        textView.setText(dVar.E1(textView.getContext()));
        fVar.location.setText(strA);
        fVar.location.setVisibility(0);
        fVar.title.setVisibility(8);
        fVar.waitTime.setVisibility(8);
        for (z zVar : this.themeParks) {
            if (TextUtils.equals(zVar.getFacilityId(), dVar.getAncestorThemeParkId())) {
                fVar.defaultImage.setText(zVar.getIconResourceId());
                break;
            }
        }
        fVar.finderItem = dVar;
        l(fVar, character, i2);
    }

    @Override // lo.b
    public int getGroupCount() {
        List<Character> list = this.characterKeys;
        if (list == null) {
            return 0;
        }
        return list.size();
    }
}
