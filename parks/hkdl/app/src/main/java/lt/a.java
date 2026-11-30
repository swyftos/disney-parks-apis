package lt;

import android.content.Context;
import android.text.TextUtils;
import android.util.SparseArray;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import au.w;
import au.x;
import au.z;
import bp.m;
import com.disney.wdpro.facility.model.Character;
import com.google.common.collect.k;
import com.h6ah4i.android.widget.advrecyclerview.expandable.RecyclerViewExpandableItemManager;
import com.squareup.picasso.v;
import java.util.List;
import kt.d;
import kt.e;
import ls.n2;
import ns.f;
import qs.u;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
public class a implements kt.b<Character, x> {
    private final w characterFacilityType;
    private List<Character> characterKeys;
    private k<String, x> characters;
    private final SparseArray<Boolean> expandCache = new SparseArray<>();
    private final RecyclerViewExpandableItemManager expandableItemManager;
    private final u facilityLocationRule;
    private final e onExpandListener;
    private final List<z> themeParks;

    /* JADX INFO: renamed from: lt.a$a, reason: collision with other inner class name */
    class C0099a implements com.squareup.picasso.e {
        final /* synthetic */ d val$holder;

        C0099a(d dVar) {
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

    private void h() {
        for (int i = 0; i < this.characterKeys.size(); i++) {
            int iJ = RecyclerViewExpandableItemManager.j(i);
            if (!i(this.characterKeys.get(i))) {
                this.expandableItemManager.b(iJ);
            }
        }
    }

    private boolean i(Character character) {
        return character != null && this.characters.J(character.getCharacterId()).size() > 1;
    }

    private void j(boolean z, int i, x xVar) {
        e eVar = this.onExpandListener;
        if (eVar != null) {
            eVar.A1(z, i, xVar);
        }
    }

    private void k(Character character, d dVar, int i) {
        l(character, dVar, i, false);
    }

    private void l(Character character, d dVar, int i, boolean z) {
        Context context = ((RecyclerView.f0) dVar).itemView.getContext();
        k70.d dVarL = new k70.d(context).l(character.getName());
        if (i(character)) {
            dVarL.l(m.a(context.getString(z ? n2.character_list_item_expanded : n2.character_list_item_collapsed)));
        } else {
            dVarL.l(dVar.location.getText().toString());
        }
        dVarL.l(m.e(context.getString(n2.finder_list_adapter_position_in_list), Integer.valueOf(i + 1), Integer.valueOf(this.characterKeys.size()))).j(n2.accessibility_button_suffix);
        ((RecyclerView.f0) dVar).itemView.setContentDescription(dVarL.toString());
    }

    private void m(RecyclerView.f0 f0Var, Character character, int i) {
        Context context = f0Var.itemView.getContext();
        List listJ = this.characters.J(character.getCharacterId());
        f0Var.itemView.setContentDescription(new k70.d(context).l(character.getName()).l(m.a(context.getString(n2.accessibility_location))).e(m.e(context.getString(n2.finder_list_adapter_position_in_list), Integer.valueOf(i + 1), Integer.valueOf(listJ.size()))).l(((au.d) listJ.get(i)).b()).j(n2.accessibility_button_suffix).toString());
    }

    private void n(Character character, d dVar) {
        if (i(character)) {
            dVar.location.setVisibility(8);
            dVar.diamond.setVisibility(0);
            dVar.waitTime.setVisibility(8);
            dVar.finderItem = null;
            return;
        }
        dVar.diamond.clearAnimation();
        dVar.diamond.setVisibility(8);
        List listJ = this.characters.J(character.getCharacterId());
        if (listJ == null || listJ.isEmpty()) {
            return;
        }
        x xVar = (x) listJ.get(0);
        dVar.finderItem = xVar;
        String strA = this.facilityLocationRule.a((au.d) xVar);
        dVar.location.setVisibility(0);
        dVar.location.setText(strA);
    }

    @Override // kt.b
    public int a() {
        List<Character> list = this.characterKeys;
        if (list == null) {
            return 0;
        }
        return list.size();
    }

    @Override // kt.b
    public int b(int i) {
        List<Character> list = this.characterKeys;
        if (list == null || this.characters == null) {
            return 0;
        }
        Character character = list.get(i);
        if (this.characters.J(character.getCharacterId()) == null) {
            return 0;
        }
        return this.characters.J(character.getCharacterId()).size();
    }

    @Override // kt.b
    public void c(List<Character> list, k<String, x> kVar) {
        this.characters = kVar;
        this.characterKeys = list;
        this.expandCache.clear();
        h();
    }

    @Override // kt.b
    public void d(d dVar, int i, int i2) {
        Character character = this.characterKeys.get(i);
        dVar.defaultImage.setVisibility(0);
        dVar.image.setVisibility(8);
        dVar.defaultImage.setText(v80.m.b(character.getIcon(), "e142"));
        v.h().l(com.google.common.base.v.b(character.getThumbnailUrl()) ? null : character.getThumbnailUrl()).j(dVar.image, new C0099a(dVar));
        ns.d.r(dVar.title, character.getName());
        dVar.waitTime.setVisibility(8);
        n(character, dVar);
        k(character, dVar, i);
    }

    @Override // kt.b
    public void e(f fVar, int i, int i2, int i3) {
        Character character = this.characterKeys.get(i);
        au.d dVar = (au.d) this.characters.J(character.getCharacterId()).get(i2);
        String strA = this.facilityLocationRule.a(dVar);
        fVar.image.setVisibility(8);
        fVar.defaultImage.setVisibility(0);
        TextView textView = fVar.defaultImage;
        textView.setText(dVar.M1(textView.getContext()));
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
        m(fVar, character, i2);
    }

    @Override // kt.b
    public void f(d dVar, boolean z, int i) {
        Character character = this.characterKeys.get(i);
        if (i(character)) {
            boolean zBooleanValue = this.expandCache.get(i, Boolean.FALSE).booleanValue();
            if (!(zBooleanValue && z) && (zBooleanValue || z)) {
                dVar.f(z, true);
                this.onExpandListener.A(((RecyclerView.f0) dVar).itemView, zBooleanValue, i, character.getCharacterId());
            } else {
                dVar.f(z, false);
            }
            this.expandCache.put(i, Boolean.valueOf(z));
            j(z, i, new au.d(character, null, null, this.characterFacilityType));
            l(character, dVar, i, z);
        }
    }

    @Override // kt.b
    public boolean g(d dVar, int i, boolean z) {
        return i(this.characterKeys.get(i));
    }
}
