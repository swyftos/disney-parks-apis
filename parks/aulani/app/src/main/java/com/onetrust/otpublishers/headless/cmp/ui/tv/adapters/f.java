package com.onetrust.otpublishers.headless.cmp.ui.tv.adapters;

import android.content.Context;
import android.content.SharedPreferences;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.RecyclerView;
import com.onetrust.otpublishers.headless.Internal.Helper.C0158h;
import com.onetrust.otpublishers.headless.Internal.Helper.C0163m;
import com.onetrust.otpublishers.headless.Internal.Helper.I;
import com.onetrust.otpublishers.headless.Internal.Log.OTLogger;
import com.onetrust.otpublishers.headless.R;
import com.onetrust.otpublishers.headless.UI.UIProperty.n;
import com.onetrust.otpublishers.headless.UI.UIProperty.u;
import com.onetrust.otpublishers.headless.cmp.ui.tv.fragments.M;
import com.onetrust.otpublishers.headless.cmp.ui.tv.fragments.Z;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.Locale;
import java.util.regex.Pattern;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: aulani-dex\classes4.dex */
public final class f extends RecyclerView.Adapter<a> {
    public static final Pattern i;
    public static final Pattern j;
    public static final Pattern k;
    public static final Pattern l;
    public final Z a;
    public final JSONArray b;
    public ArrayList c;
    public int d;
    public ArrayList<JSONObject> e;
    public ArrayList<String> f;
    public final FragmentActivity g;
    public final u h;

    public static final class a extends RecyclerView.ViewHolder {
        public final TextView a;
        public final LinearLayout b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(View view) {
            super(view);
            Intrinsics.checkNotNullParameter(view, "itemView");
            View viewFindViewById = view.findViewById(R.id.tv_grp_name);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
            this.a = (TextView) viewFindViewById;
            View viewFindViewById2 = view.findViewById(R.id.tv_grp_layout);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
            this.b = (LinearLayout) viewFindViewById2;
        }

        public final LinearLayout a() {
            return this.b;
        }

        public final TextView b() {
            return this.a;
        }
    }

    public static final class b implements Comparator<JSONObject> {
        public static int a(JSONObject jSONObject, JSONObject jSONObject2) {
            JSONException e;
            String lowerCase;
            Intrinsics.checkNotNullParameter(jSONObject, "firstObj");
            Intrinsics.checkNotNullParameter(jSONObject2, "secondObj");
            String str = "";
            try {
                String string = jSONObject.getString("name");
                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                Locale locale = Locale.ROOT;
                lowerCase = string.toLowerCase(locale);
                Intrinsics.checkNotNullExpressionValue(lowerCase, "this as java.lang.String).toLowerCase(Locale.ROOT)");
                try {
                    String string2 = jSONObject2.getString("name");
                    Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
                    String lowerCase2 = string2.toLowerCase(locale);
                    Intrinsics.checkNotNullExpressionValue(lowerCase2, "this as java.lang.String).toLowerCase(Locale.ROOT)");
                    str = lowerCase2;
                } catch (JSONException e2) {
                    e = e2;
                    OTLogger.c("TVSdkList", "error while sorting VL json object lists,err : " + e);
                }
            } catch (JSONException e3) {
                e = e3;
                lowerCase = "";
            }
            return lowerCase.compareTo(str);
        }

        @Override // java.util.Comparator
        public final /* bridge */ /* synthetic */ int compare(JSONObject jSONObject, JSONObject jSONObject2) {
            return a(jSONObject, jSONObject2);
        }
    }

    static {
        Pattern patternCompile = Pattern.compile("([a-f]).*");
        Intrinsics.checkNotNullExpressionValue(patternCompile, "compile(...)");
        i = patternCompile;
        Pattern patternCompile2 = Pattern.compile("([g-l]).*");
        Intrinsics.checkNotNullExpressionValue(patternCompile2, "compile(...)");
        j = patternCompile2;
        Pattern patternCompile3 = Pattern.compile("([m-r]).*");
        Intrinsics.checkNotNullExpressionValue(patternCompile3, "compile(...)");
        k = patternCompile3;
        Pattern patternCompile4 = Pattern.compile("([s-z]).*");
        Intrinsics.checkNotNullExpressionValue(patternCompile4, "compile(...)");
        l = patternCompile4;
    }

    /* JADX WARN: Code duplicated, block: B:10:0x008a  */
    /* JADX WARN: Code duplicated, block: B:12:0x008e  */
    /* JADX WARN: Code duplicated, block: B:13:0x0094  */
    /* JADX WARN: Code duplicated, block: B:16:0x00a5  */
    /* JADX WARN: Code duplicated, block: B:17:0x00b1  */
    public f(FragmentActivity fragmentActivity, Z z, ArrayList arrayList, u uVar) {
        com.onetrust.otpublishers.headless.Internal.Preferences.e eVar;
        com.onetrust.otpublishers.headless.Internal.Preferences.a aVar;
        com.onetrust.otpublishers.headless.Internal.Preferences.h hVar;
        Intrinsics.checkNotNullParameter(fragmentActivity, "context");
        Intrinsics.checkNotNullParameter(z, "mListener");
        Intrinsics.checkNotNullParameter(uVar, "pcProperty");
        this.a = z;
        this.c = new ArrayList();
        this.e = new ArrayList<>();
        this.c = arrayList;
        this.g = fragmentActivity;
        Intrinsics.checkNotNullParameter(fragmentActivity, "ctx");
        new JSONObject();
        new JSONObject();
        Intrinsics.checkNotNull(fragmentActivity);
        boolean z2 = false;
        SharedPreferences sharedPreferences = fragmentActivity.getSharedPreferences("com.onetrust.otpublishers.headless.preference.OT_CMP_DEFAULT_USER", 0);
        boolean z3 = com.onetrust.otpublishers.headless.cmp.g.a;
        if (z3) {
            if (C0158h.a(Boolean.FALSE, (z3 ? new com.onetrust.otpublishers.headless.Internal.Preferences.e((Context) fragmentActivity, ".OT_CMP_DEFAULT_USER", 0) : new com.onetrust.otpublishers.headless.Internal.Preferences.e((Context) fragmentActivity, "OTT_DEFAULT_USER", 0)).b(), "OT_ENABLE_MULTI_PROFILE")) {
                String string = sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", "");
                OTLogger.a("OTCMP", 3, "activeprofileId = " + string);
                aVar = new com.onetrust.otpublishers.headless.Internal.Preferences.a(fragmentActivity, sharedPreferences, string);
                z2 = true;
                hVar = null;
            } else {
                if (com.onetrust.otpublishers.headless.cmp.g.a) {
                    eVar = new com.onetrust.otpublishers.headless.Internal.Preferences.e((Context) fragmentActivity, ".OT_CMP_DEFAULT_USER", 0);
                } else {
                    eVar = new com.onetrust.otpublishers.headless.Internal.Preferences.e((Context) fragmentActivity, "OTT_DEFAULT_USER", 0);
                }
                if (C0158h.a(Boolean.FALSE, eVar.b(), "OT_ENABLE_MULTI_PROFILE")) {
                    hVar = new com.onetrust.otpublishers.headless.Internal.Preferences.h(fragmentActivity, sharedPreferences, sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", ""));
                    z2 = true;
                    aVar = null;
                } else {
                    aVar = null;
                    hVar = null;
                }
            }
        } else {
            if (com.onetrust.otpublishers.headless.cmp.g.a) {
                eVar = new com.onetrust.otpublishers.headless.Internal.Preferences.e((Context) fragmentActivity, ".OT_CMP_DEFAULT_USER", 0);
            } else {
                eVar = new com.onetrust.otpublishers.headless.Internal.Preferences.e((Context) fragmentActivity, "OTT_DEFAULT_USER", 0);
            }
            if (C0158h.a(Boolean.FALSE, eVar.b(), "OT_ENABLE_MULTI_PROFILE")) {
                hVar = new com.onetrust.otpublishers.headless.Internal.Preferences.h(fragmentActivity, sharedPreferences, sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", ""));
                z2 = true;
                aVar = null;
            } else {
                aVar = null;
                hVar = null;
            }
        }
        if (com.onetrust.otpublishers.headless.cmp.g.a && z2) {
            sharedPreferences = aVar;
        } else if (z2) {
            sharedPreferences = hVar;
        }
        String strA = com.onetrust.otpublishers.headless.Internal.c.a(sharedPreferences, "OT_CMP_CONSENT_STATUS_MAP", null, sharedPreferences);
        String string2 = sharedPreferences.getString("OT_CMP_LI_STATUS_MAP", null);
        if (strA != null && strA.length() != 0) {
            new JSONObject(strA);
        }
        if (string2 != null && string2.length() != 0) {
            new JSONObject(string2);
        }
        JSONArray jSONArray = new JSONArray();
        String string3 = sharedPreferences.getString("OT_CMP_PC_GROUPS", "");
        if (string3 != null && string3.length() != 0) {
            jSONArray = new JSONArray(string3);
        }
        this.b = jSONArray;
        this.h = uVar;
    }

    public final void a(ArrayList arrayList, JSONObject jSONObject) throws JSONException {
        String string = jSONObject.getString("Name");
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        String lowerCase = string.toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(lowerCase, "this as java.lang.String).toLowerCase(Locale.ROOT)");
        int length = lowerCase.length() - 1;
        int i2 = 0;
        boolean z = false;
        while (i2 <= length) {
            boolean z2 = Intrinsics.compare(lowerCase.charAt(!z ? i2 : length), 32) <= 0;
            if (z) {
                if (!z2) {
                    break;
                } else {
                    length--;
                }
            } else if (z2) {
                i2++;
            } else {
                z = true;
            }
        }
        String string2 = lowerCase.subSequence(i2, length + 1).toString();
        ArrayList<String> arrayList2 = this.f;
        if (arrayList2 != null && arrayList2.contains("A_F") && i.matcher(string2).matches()) {
            arrayList.add(jSONObject);
        }
        ArrayList<String> arrayList3 = this.f;
        if (arrayList3 != null && arrayList3.contains("G_L") && j.matcher(string2).matches()) {
            arrayList.add(jSONObject);
        }
        ArrayList<String> arrayList4 = this.f;
        if (arrayList4 != null && arrayList4.contains("M_R") && k.matcher(string2).matches()) {
            arrayList.add(jSONObject);
        }
        ArrayList<String> arrayList5 = this.f;
        if (arrayList5 != null && arrayList5.contains("S_Z") && l.matcher(string2).matches()) {
            arrayList.add(jSONObject);
        }
    }

    public final ArrayList<JSONObject> b() {
        JSONArray jSONArray;
        ArrayList arrayList = this.c;
        if (arrayList != null) {
            new C0163m(this.g);
            jSONArray = C0163m.a(arrayList, this.b);
        } else {
            jSONArray = null;
        }
        if (jSONArray == null) {
            jSONArray = new JSONArray();
        }
        this.e = new ArrayList<>();
        if (this.f == null) {
            this.f = new ArrayList<>();
        }
        if (com.onetrust.otpublishers.headless.Internal.a.a(jSONArray)) {
            OTLogger.c("TVSdkList", "setSDKListData: Empty data found for SDKs");
            return this.e;
        }
        int length = jSONArray.length();
        for (int i2 = 0; i2 < length; i2++) {
            try {
                JSONObject jSONObject = jSONArray.getJSONObject(i2);
                ArrayList<String> arrayList2 = this.f;
                if (arrayList2 == null || !arrayList2.isEmpty()) {
                    ArrayList<JSONObject> arrayList3 = this.e;
                    Intrinsics.checkNotNull(jSONObject);
                    a(arrayList3, jSONObject);
                } else {
                    this.e.add(jSONObject);
                }
            } catch (JSONException e) {
                OTLogger.c("TVSdkList", "error while constructing SDK List json object lists,err : " + e);
            }
        }
        Collections.sort(this.e, new b());
        return this.e;
    }

    public final int getItemCount() {
        return this.e.size();
    }

    public final /* bridge */ /* synthetic */ void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i2) {
        a((a) viewHolder);
    }

    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup viewGroup, int i2) {
        Intrinsics.checkNotNullParameter(viewGroup, "parent");
        View viewInflate = LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.ot_pc_list_item_tv_wcag, viewGroup, false);
        Intrinsics.checkNotNullExpressionValue(viewInflate, "inflate(...)");
        return new a(viewInflate);
    }

    public final void onViewAttachedToWindow(RecyclerView.ViewHolder viewHolder) {
        a aVar = (a) viewHolder;
        Intrinsics.checkNotNullParameter(aVar, "holder");
        super.onViewAttachedToWindow(aVar);
        if (aVar.getAdapterPosition() == this.d) {
            ((RecyclerView.ViewHolder) aVar).itemView.requestFocus();
        }
    }

    public final void a(final a aVar) {
        n nVarS;
        n nVarS2;
        JSONObject jSONObject;
        JSONException e;
        Intrinsics.checkNotNullParameter(aVar, "holder");
        final int adapterPosition = aVar.getAdapterPosition();
        OTLogger.e("TVSdkList", "filtered sdks count " + this.e.size());
        final JSONObject jSONObject2 = new JSONObject();
        if (this.e != null) {
            try {
                aVar.setIsRecyclable(false);
                JSONObject jSONObject3 = this.e.get(adapterPosition);
                Intrinsics.checkNotNullExpressionValue(jSONObject3, "get(...)");
                jSONObject = jSONObject3;
                try {
                    com.onetrust.otpublishers.headless.UI.Helper.i.a((Context) this.g, aVar.b(), jSONObject.getString("Name"), I.b(this.g));
                } catch (JSONException e2) {
                    e = e2;
                    OTLogger.c("OneTrust", "exception thrown when rendering SDKs, err : " + e.getMessage());
                }
            } catch (JSONException e3) {
                jSONObject = jSONObject2;
                e = e3;
            }
            jSONObject2 = jSONObject;
        }
        TextView textViewB = aVar.b();
        u uVar = this.h;
        String strA = null;
        textViewB.setTextColor(com.onetrust.otpublishers.headless.cmp.ui.b.a(0, (uVar == null || (nVarS2 = uVar.s()) == null) ? null : nVarS2.b()));
        LinearLayout linearLayoutA = aVar.a();
        u uVar2 = this.h;
        if (uVar2 != null && (nVarS = uVar2.s()) != null) {
            strA = nVarS.a();
        }
        linearLayoutA.setBackgroundColor(com.onetrust.otpublishers.headless.cmp.ui.b.a(0, strA));
        ((RecyclerView.ViewHolder) aVar).itemView.setOnFocusChangeListener(new View.OnFocusChangeListener() { // from class: com.onetrust.otpublishers.headless.cmp.ui.tv.adapters.f$$ExternalSyntheticLambda0
            @Override // android.view.View.OnFocusChangeListener
            public final void onFocusChange(View view, boolean z) {
                f.a(this.f$0, jSONObject2, adapterPosition, aVar, view, z);
            }
        });
        ((RecyclerView.ViewHolder) aVar).itemView.setOnKeyListener(new View.OnKeyListener() { // from class: com.onetrust.otpublishers.headless.cmp.ui.tv.adapters.f$$ExternalSyntheticLambda1
            @Override // android.view.View.OnKeyListener
            public final boolean onKey(View view, int i2, KeyEvent keyEvent) {
                return f.a(this.f$0, aVar, view, i2, keyEvent);
            }
        });
        if (com.onetrust.otpublishers.headless.accessibility.a.c(this.g)) {
            View view = ((RecyclerView.ViewHolder) aVar).itemView;
            Intrinsics.checkNotNullExpressionValue(view, "itemView");
            com.onetrust.otpublishers.headless.UI.Helper.k.b(view, R.id.sdk_list_accessibility_focus_bridge_left);
            if (aVar.getAdapterPosition() == this.e.size() - 1) {
                View view2 = ((RecyclerView.ViewHolder) aVar).itemView;
                view2.setNextFocusDownId(view2.getId());
                View view3 = ((RecyclerView.ViewHolder) aVar).itemView;
                view3.setNextFocusForwardId(view3.getId());
            }
            if (aVar.getAdapterPosition() == 0) {
                ((RecyclerView.ViewHolder) aVar).itemView.setNextFocusUpId(R.id.sdk_list_filter_accessibility_focus_bridge);
            }
        }
    }

    public static final void a(f fVar, JSONObject jSONObject, int i2, a aVar, View view, boolean z) {
        n nVar;
        n nVar2;
        n nVar3;
        n nVar4;
        Intrinsics.checkNotNullParameter(fVar, "this$0");
        Intrinsics.checkNotNullParameter(jSONObject, "$finalSdkObj");
        Intrinsics.checkNotNullParameter(aVar, "$holder");
        String str = null;
        if (z) {
            Z z2 = fVar.a;
            z2.F = i2;
            z2.w = false;
            if (jSONObject != null) {
                z2.a(jSONObject);
            }
            TextView textView = aVar.a;
            u uVar = fVar.h;
            textView.setTextColor(com.onetrust.otpublishers.headless.cmp.ui.b.a(0, (uVar == null || (nVar4 = uVar.Q) == null) ? null : nVar4.d));
            LinearLayout linearLayout = aVar.b;
            u uVar2 = fVar.h;
            if (uVar2 != null && (nVar3 = uVar2.Q) != null) {
                str = nVar3.c;
            }
            linearLayout.setBackgroundColor(com.onetrust.otpublishers.headless.cmp.ui.b.a(0, str));
            if (aVar.getAdapterPosition() == -1 || aVar.getAdapterPosition() == fVar.d) {
                return;
            }
            fVar.d = aVar.getAdapterPosition();
            return;
        }
        TextView textView2 = aVar.a;
        u uVar3 = fVar.h;
        textView2.setTextColor(com.onetrust.otpublishers.headless.cmp.ui.b.a(0, (uVar3 == null || (nVar2 = uVar3.Q) == null) ? null : nVar2.b));
        LinearLayout linearLayout2 = aVar.b;
        u uVar4 = fVar.h;
        if (uVar4 != null && (nVar = uVar4.Q) != null) {
            str = nVar.a;
        }
        linearLayout2.setBackgroundColor(com.onetrust.otpublishers.headless.cmp.ui.b.a(0, str));
    }

    public static final boolean a(f fVar, a aVar, View view, int i2, KeyEvent keyEvent) {
        n nVar;
        n nVar2;
        Intrinsics.checkNotNullParameter(fVar, "this$0");
        Intrinsics.checkNotNullParameter(aVar, "$holder");
        Intrinsics.checkNotNull(keyEvent);
        Button button = null;
        str = null;
        String str = null;
        Button button2 = null;
        Button button3 = null;
        Button button4 = null;
        if (com.onetrust.otpublishers.headless.UI.Helper.i.a(i2, keyEvent) == 22) {
            fVar.d = aVar.getAdapterPosition();
            Z z = fVar.a;
            z.w = true;
            M m = z.j;
            if (m != null) {
                m.b(true);
            }
            TextView textView = aVar.a;
            u uVar = fVar.h;
            textView.setTextColor(com.onetrust.otpublishers.headless.cmp.ui.b.a(-7829368, (uVar == null || (nVar2 = uVar.Q) == null) ? null : nVar2.f));
            LinearLayout linearLayout = aVar.b;
            u uVar2 = fVar.h;
            if (uVar2 != null && (nVar = uVar2.Q) != null) {
                str = nVar.e;
            }
            linearLayout.setBackgroundColor(com.onetrust.otpublishers.headless.cmp.ui.b.a(-16777216, str));
            return true;
        }
        if (aVar.getAdapterPosition() == 0 && com.onetrust.otpublishers.headless.UI.Helper.i.a(i2, keyEvent) == 25) {
            Z z2 = fVar.a;
            if (Intrinsics.areEqual(z2.t, "A_F")) {
                Button button5 = z2.n;
                if (button5 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("filterAlphabetAF");
                } else {
                    button2 = button5;
                }
                button2.requestFocus();
            } else if (Intrinsics.areEqual(z2.t, "G_L")) {
                Button button6 = z2.o;
                if (button6 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("filterAlphabetGL");
                } else {
                    button3 = button6;
                }
                button3.requestFocus();
            } else if (Intrinsics.areEqual(z2.t, "M_R")) {
                Button button7 = z2.p;
                if (button7 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("filterAlphabetMR");
                } else {
                    button4 = button7;
                }
                button4.requestFocus();
            } else if (Intrinsics.areEqual(z2.t, "S_Z")) {
                Button button8 = z2.q;
                if (button8 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("filterAlphabetSZ");
                } else {
                    button = button8;
                }
                button.requestFocus();
            }
            return true;
        }
        if (aVar.getAdapterPosition() == fVar.e.size() - 1 && com.onetrust.otpublishers.headless.UI.Helper.i.a(i2, keyEvent) == 26) {
            aVar.b.requestFocus();
            return true;
        }
        if (com.onetrust.otpublishers.headless.UI.Helper.i.a(i2, keyEvent) != 23) {
            return false;
        }
        fVar.a.getClass();
        return true;
    }

    public final void a() {
        this.d = 0;
    }
}
