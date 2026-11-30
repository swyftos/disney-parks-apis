package com.disney.wdpro.facilityui.fragments.finders.adapters;

import android.content.Context;
import android.text.TextUtils;
import android.util.SparseArray;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import ap.d;
import ap.e;
import com.disney.wdpro.commons.utils.m;
import com.disney.wdpro.facility.model.Character;
import com.disney.wdpro.facilityui.adapters.f;
import com.disney.wdpro.facilityui.business.u;
import com.disney.wdpro.facilityui.o2;
import com.disney.wdpro.support.util.p;
import com.google.common.base.y;
import com.google.common.collect.o;
import com.h6ah4i.android.widget.advrecyclerview.expandable.RecyclerViewExpandableItemManager;
import com.squareup.picasso.Callback;
import com.squareup.picasso.Picasso;
import gp.a0;
import gp.w;
import gp.x;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public class a implements ap.b<Character, x> {
    private final w characterFacilityType;
    private List<Character> characterKeys;
    private o<String, x> characters;
    private final SparseArray<Boolean> expandCache = new SparseArray<>();
    private final RecyclerViewExpandableItemManager expandableItemManager;
    private final u facilityLocationRule;
    private final e onExpandListener;
    private final List<a0> themeParks;

    /* JADX INFO: renamed from: com.disney.wdpro.facilityui.fragments.finders.adapters.a$a, reason: collision with other inner class name */
    class C0016a implements Callback {
        final /* synthetic */ d val$holder;

        C0016a(d dVar) {
            this.val$holder = dVar;
        }

        public void onError(Exception exc) {
        }

        public void onSuccess() {
            this.val$holder.defaultImage.setVisibility(8);
            this.val$holder.image.setVisibility(0);
        }
    }

    public a(e eVar, w wVar, List<a0> list, u uVar, RecyclerViewExpandableItemManager recyclerViewExpandableItemManager) {
        this.onExpandListener = eVar;
        this.characterFacilityType = wVar;
        this.themeParks = list;
        this.facilityLocationRule = uVar;
        this.expandableItemManager = recyclerViewExpandableItemManager;
    }

    private void a() {
        for (int i = 0; i < this.characterKeys.size(); i++) {
            int iJ = RecyclerViewExpandableItemManager.j(i);
            if (!b(this.characterKeys.get(i))) {
                this.expandableItemManager.b(iJ);
            }
        }
    }

    private boolean b(Character character) {
        return character != null && this.characters.get(character.getCharacterId()).size() > 1;
    }

    private void i(boolean z, int i, x xVar) {
        e eVar = this.onExpandListener;
        if (eVar != null) {
            eVar.O(z, i, xVar);
        }
    }

    private void j(Character character, d dVar, int i) {
        k(character, dVar, i, false);
    }

    private void k(Character character, d dVar, int i, boolean z) {
        Context context = ((RecyclerView.g0) dVar).itemView.getContext();
        com.disney.wdpro.support.accessibility.d dVarM = new com.disney.wdpro.support.accessibility.d(context).m(character.getName());
        if (b(character)) {
            dVarM.m(m.a(context.getString(z ? o2.character_list_item_expanded : o2.character_list_item_collapsed)));
        } else {
            dVarM.m(dVar.location.getText().toString());
        }
        dVarM.m(m.e(context.getString(o2.finder_list_adapter_position_in_list), new Object[]{Integer.valueOf(i + 1), Integer.valueOf(this.characterKeys.size())})).k(o2.accessibility_button_suffix);
        ((RecyclerView.g0) dVar).itemView.setContentDescription(dVarM.toString());
    }

    private void l(RecyclerView.g0 g0Var, Character character, int i) {
        Context context = g0Var.itemView.getContext();
        List list = this.characters.get(character.getCharacterId());
        g0Var.itemView.setContentDescription(new com.disney.wdpro.support.accessibility.d(context).m(character.getName()).m(m.a(context.getString(o2.accessibility_location))).f(m.e(context.getString(o2.finder_list_adapter_position_in_list), new Object[]{Integer.valueOf(i + 1), Integer.valueOf(list.size())})).m(((gp.d) list.get(i)).b()).k(o2.accessibility_button_suffix).toString());
    }

    private void m(Character character, d dVar) {
        if (b(character)) {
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
        String strA = this.facilityLocationRule.a((gp.d) xVar);
        dVar.location.setVisibility(0);
        dVar.location.setText(strA);
    }

    @Override // ap.b
    public int c(int i) {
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

    @Override // ap.b
    public void d(List<Character> list, o<String, x> oVar) {
        this.characters = oVar;
        this.characterKeys = list;
        this.expandCache.clear();
        a();
    }

    @Override // ap.b
    public boolean e(d dVar, int i, boolean z) {
        return b(this.characterKeys.get(i));
    }

    @Override // ap.b
    public void f(d dVar, boolean z, int i) {
        Character character = this.characterKeys.get(i);
        if (b(character)) {
            boolean zBooleanValue = this.expandCache.get(i, Boolean.FALSE).booleanValue();
            if (!(zBooleanValue && z) && (zBooleanValue || z)) {
                dVar.c(z, true);
                this.onExpandListener.h(((RecyclerView.g0) dVar).itemView, zBooleanValue, i, character.getCharacterId());
            } else {
                dVar.c(z, false);
            }
            this.expandCache.put(i, Boolean.valueOf(z));
            i(z, i, new gp.d(character, null, null, this.characterFacilityType));
            k(character, dVar, i, z);
        }
    }

    @Override // ap.b
    public void g(d dVar, int i, int i2) {
        Character character = this.characterKeys.get(i);
        dVar.defaultImage.setVisibility(0);
        dVar.image.setVisibility(8);
        dVar.defaultImage.setText(p.b(character.getIcon(), gp.d.DEFAULT_HEX_ICON));
        Picasso.get().load(y.b(character.getThumbnailUrl()) ? null : character.getThumbnailUrl()).into(dVar.image, new C0016a(dVar));
        com.disney.wdpro.facilityui.adapters.d.r(dVar.title, character.getName());
        dVar.waitTime.setVisibility(8);
        m(character, dVar);
        j(character, dVar, i);
    }

    @Override // ap.b
    public int getGroupCount() {
        List<Character> list = this.characterKeys;
        if (list == null) {
            return 0;
        }
        return list.size();
    }

    @Override // ap.b
    public void h(f fVar, int i, int i2, int i3) {
        Character character = this.characterKeys.get(i);
        gp.d dVar = (gp.d) this.characters.get(character.getCharacterId()).get(i2);
        String strA = this.facilityLocationRule.a(dVar);
        fVar.image.setVisibility(8);
        fVar.defaultImage.setVisibility(0);
        TextView textView = fVar.defaultImage;
        textView.setText(dVar.getFinderIcon(textView.getContext()));
        fVar.location.setText(strA);
        fVar.location.setVisibility(0);
        fVar.title.setVisibility(8);
        fVar.waitTime.setVisibility(8);
        for (a0 a0Var : this.themeParks) {
            if (TextUtils.equals(a0Var.getFacilityId(), dVar.getAncestorThemeParkId())) {
                fVar.defaultImage.setText(a0Var.getIconResourceId());
                break;
            }
        }
        fVar.finderItem = dVar;
        l(fVar, character, i2);
    }
}
