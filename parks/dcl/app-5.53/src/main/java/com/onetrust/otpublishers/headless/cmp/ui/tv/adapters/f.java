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
import com.onetrust.otpublishers.headless.Internal.Log.OTLogger;
import com.onetrust.otpublishers.headless.R$id;
import com.onetrust.otpublishers.headless.R$layout;
import com.onetrust.otpublishers.headless.cmp.ui.tv.fragments.F;
import com.onetrust.otpublishers.headless.cmp.ui.tv.fragments.H;
import com.onetrust.otpublishers.headless.cmp.ui.uiproperty.n;
import com.onetrust.otpublishers.headless.cmp.ui.uiproperty.u;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.Locale;
import java.util.regex.Pattern;
import kotlin.LazyKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes6.dex */
@SourceDebugExtension({"SMAP\nOTCMPTVSDKListAdapter.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OTCMPTVSDKListAdapter.kt\ncom/onetrust/otpublishers/headless/cmp/ui/tv/adapters/OTCMPTVSDKListAdapter\n+ 2 Strings.kt\nkotlin/text/StringsKt__StringsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,307:1\n107#2:308\n79#2,22:309\n1#3:331\n*S KotlinDebug\n*F\n+ 1 OTCMPTVSDKListAdapter.kt\ncom/onetrust/otpublishers/headless/cmp/ui/tv/adapters/OTCMPTVSDKListAdapter\n*L\n119#1:308\n119#1:309,22\n*E\n"})
public final class f extends RecyclerView.Adapter<a> {
    public static final Pattern k;
    public static final Pattern l;
    public static final Pattern m;
    public static final Pattern n;
    public final H a;
    public final boolean b;
    public final JSONArray c;
    public ArrayList d;
    public int e;
    public ArrayList<JSONObject> f;
    public ArrayList<String> g;
    public final FragmentActivity h;
    public final u i;
    public H.c j;

    public static final class a extends RecyclerView.ViewHolder {
        public final TextView a;
        public final LinearLayout b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(View view) {
            super(view);
            Intrinsics.checkNotNullParameter(view, "itemView");
            View viewFindViewById = view.findViewById(R$id.tv_grp_name);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
            this.a = (TextView) viewFindViewById;
            View viewFindViewById2 = view.findViewById(R$id.tv_grp_layout);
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
        k = patternCompile;
        Pattern patternCompile2 = Pattern.compile("([g-l]).*");
        Intrinsics.checkNotNullExpressionValue(patternCompile2, "compile(...)");
        l = patternCompile2;
        Pattern patternCompile3 = Pattern.compile("([m-r]).*");
        Intrinsics.checkNotNullExpressionValue(patternCompile3, "compile(...)");
        m = patternCompile3;
        Pattern patternCompile4 = Pattern.compile("([s-z]).*");
        Intrinsics.checkNotNullExpressionValue(patternCompile4, "compile(...)");
        n = patternCompile4;
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0093  */
    /* JADX WARN: Code duplicated, block: B:12:0x0097  */
    /* JADX WARN: Code duplicated, block: B:13:0x009d  */
    /* JADX WARN: Code duplicated, block: B:16:0x00ae  */
    /* JADX WARN: Code duplicated, block: B:17:0x00ba  */
    public f(FragmentActivity fragmentActivity, H h, ArrayList arrayList, u uVar, boolean z) {
        com.onetrust.otpublishers.headless.Internal.Preferences.e eVar;
        com.onetrust.otpublishers.headless.Internal.Preferences.a aVar;
        com.onetrust.otpublishers.headless.Internal.Preferences.g gVar;
        Intrinsics.checkNotNullParameter(fragmentActivity, "context");
        Intrinsics.checkNotNullParameter(h, "mListener");
        Intrinsics.checkNotNullParameter(uVar, "pcProperty");
        this.a = h;
        this.b = z;
        this.d = new ArrayList();
        this.f = new ArrayList<>();
        this.d = arrayList;
        this.h = fragmentActivity;
        Intrinsics.checkNotNullParameter(fragmentActivity, "ctx");
        new JSONObject();
        new JSONObject();
        LazyKt.lazy(new com.onetrust.otpublishers.headless.cmp.b.C0063b(fragmentActivity));
        Intrinsics.checkNotNull(fragmentActivity);
        boolean z2 = false;
        SharedPreferences sharedPreferences = fragmentActivity.getSharedPreferences("com.onetrust.otpublishers.headless.preference.OT_CMP_DEFAULT_USER", 0);
        boolean z3 = com.onetrust.otpublishers.headless.cmp.h.a;
        if (z3) {
            if (com.onetrust.otpublishers.headless.Internal.Helper.d.a(Boolean.FALSE, (z3 ? new com.onetrust.otpublishers.headless.Internal.Preferences.e((Context) fragmentActivity, ".OT_CMP_DEFAULT_USER", 0) : new com.onetrust.otpublishers.headless.Internal.Preferences.e((Context) fragmentActivity, "OTT_DEFAULT_USER", 0)).b(), "OT_ENABLE_MULTI_PROFILE")) {
                String string = sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", "");
                OTLogger.a("OTCMP", 3, "activeprofileId = " + string);
                aVar = new com.onetrust.otpublishers.headless.Internal.Preferences.a(fragmentActivity, sharedPreferences, string);
                z2 = true;
                gVar = null;
            } else {
                if (com.onetrust.otpublishers.headless.cmp.h.a) {
                    eVar = new com.onetrust.otpublishers.headless.Internal.Preferences.e((Context) fragmentActivity, ".OT_CMP_DEFAULT_USER", 0);
                } else {
                    eVar = new com.onetrust.otpublishers.headless.Internal.Preferences.e((Context) fragmentActivity, "OTT_DEFAULT_USER", 0);
                }
                if (com.onetrust.otpublishers.headless.Internal.Helper.d.a(Boolean.FALSE, eVar.b(), "OT_ENABLE_MULTI_PROFILE")) {
                    gVar = new com.onetrust.otpublishers.headless.Internal.Preferences.g(fragmentActivity, sharedPreferences, sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", ""));
                    z2 = true;
                    aVar = null;
                } else {
                    aVar = null;
                    gVar = null;
                }
            }
        } else {
            if (com.onetrust.otpublishers.headless.cmp.h.a) {
                eVar = new com.onetrust.otpublishers.headless.Internal.Preferences.e((Context) fragmentActivity, ".OT_CMP_DEFAULT_USER", 0);
            } else {
                eVar = new com.onetrust.otpublishers.headless.Internal.Preferences.e((Context) fragmentActivity, "OTT_DEFAULT_USER", 0);
            }
            if (com.onetrust.otpublishers.headless.Internal.Helper.d.a(Boolean.FALSE, eVar.b(), "OT_ENABLE_MULTI_PROFILE")) {
                gVar = new com.onetrust.otpublishers.headless.Internal.Preferences.g(fragmentActivity, sharedPreferences, sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", ""));
                z2 = true;
                aVar = null;
            } else {
                aVar = null;
                gVar = null;
            }
        }
        if (com.onetrust.otpublishers.headless.cmp.h.a && z2) {
            sharedPreferences = aVar;
        } else if (z2) {
            sharedPreferences = gVar;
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
        this.c = jSONArray;
        this.i = uVar;
    }

    public final void a(ArrayList arrayList, JSONObject jSONObject) throws JSONException {
        String string = jSONObject.getString("Name");
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        String lowerCase = string.toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(lowerCase, "this as java.lang.String).toLowerCase(Locale.ROOT)");
        int length = lowerCase.length() - 1;
        int i = 0;
        boolean z = false;
        while (i <= length) {
            boolean z2 = Intrinsics.compare(lowerCase.charAt(!z ? i : length), 32) <= 0;
            if (z) {
                if (!z2) {
                    break;
                } else {
                    length--;
                }
            } else if (z2) {
                i++;
            } else {
                z = true;
            }
        }
        String string2 = lowerCase.subSequence(i, length + 1).toString();
        ArrayList<String> arrayList2 = this.g;
        if (arrayList2 != null && arrayList2.contains("A_F") && k.matcher(string2).matches()) {
            arrayList.add(jSONObject);
        }
        ArrayList<String> arrayList3 = this.g;
        if (arrayList3 != null && arrayList3.contains("G_L") && l.matcher(string2).matches()) {
            arrayList.add(jSONObject);
        }
        ArrayList<String> arrayList4 = this.g;
        if (arrayList4 != null && arrayList4.contains("M_R") && m.matcher(string2).matches()) {
            arrayList.add(jSONObject);
        }
        ArrayList<String> arrayList5 = this.g;
        if (arrayList5 != null && arrayList5.contains("S_Z") && n.matcher(string2).matches()) {
            arrayList.add(jSONObject);
        }
    }

    public final ArrayList<JSONObject> b() {
        JSONArray jSONArray;
        ArrayList arrayList = this.d;
        if (arrayList != null) {
            new com.onetrust.otpublishers.headless.cmp.b(this.h);
            jSONArray = com.onetrust.otpublishers.headless.cmp.b.a(arrayList, this.c);
        } else {
            jSONArray = new JSONArray();
        }
        this.f = new ArrayList<>();
        if (this.g == null) {
            this.g = new ArrayList<>();
        }
        if (com.onetrust.otpublishers.headless.Internal.a.a(jSONArray)) {
            OTLogger.c("TVSdkList", "setSDKListData: Empty data found for SDKs");
            return this.f;
        }
        int length = jSONArray.length();
        for (int i = 0; i < length; i++) {
            try {
                JSONObject jSONObject = jSONArray.getJSONObject(i);
                ArrayList<String> arrayList2 = this.g;
                if (arrayList2 == null || !arrayList2.isEmpty()) {
                    ArrayList<JSONObject> arrayList3 = this.f;
                    Intrinsics.checkNotNull(jSONObject);
                    a(arrayList3, jSONObject);
                } else {
                    this.f.add(jSONObject);
                }
            } catch (JSONException e) {
                OTLogger.c("TVSdkList", "error while constructing SDK List json object lists,err : " + e);
            }
        }
        Collections.sort(this.f, new b());
        return this.f;
    }

    public final int getItemCount() {
        return this.f.size();
    }

    public final /* bridge */ /* synthetic */ void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
        a((a) viewHolder);
    }

    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup viewGroup, int i) {
        Intrinsics.checkNotNullParameter(viewGroup, "parent");
        View viewInflate = LayoutInflater.from(viewGroup.getContext()).inflate(R$layout.ot_pc_list_item_tv_wcag, viewGroup, false);
        Intrinsics.checkNotNullExpressionValue(viewInflate, "inflate(...)");
        return new a(viewInflate);
    }

    public final void onViewAttachedToWindow(RecyclerView.ViewHolder viewHolder) {
        a aVar = (a) viewHolder;
        Intrinsics.checkNotNullParameter(aVar, "holder");
        super.onViewAttachedToWindow(aVar);
        if (aVar.getAdapterPosition() == this.e) {
            ((RecyclerView.ViewHolder) aVar).itemView.requestFocus();
        }
    }

    public final void a(final a aVar) {
        n nVarT;
        n nVarT2;
        Intrinsics.checkNotNullParameter(aVar, "holder");
        final int adapterPosition = aVar.getAdapterPosition();
        OTLogger.e("TVSdkList", "filtered sdks count " + this.f.size());
        final Ref.ObjectRef objectRef = new Ref.ObjectRef();
        objectRef.element = new JSONObject();
        if (this.f != null) {
            try {
                aVar.setIsRecyclable(false);
                JSONObject jSONObject = this.f.get(adapterPosition);
                Intrinsics.checkNotNullExpressionValue(jSONObject, "get(...)");
                objectRef.element = jSONObject;
                com.onetrust.otpublishers.headless.cmp.ui.helper.h.a((Context) this.h, aVar.b(), ((JSONObject) objectRef.element).getString("Name"), com.onetrust.otpublishers.headless.Internal.Helper.k.a(this.h));
            } catch (JSONException e) {
                OTLogger.c("OneTrust", "exception thrown when rendering SDKs, err : " + e.getMessage());
            }
        }
        TextView textViewB = aVar.b();
        u uVar = this.i;
        textViewB.setTextColor(com.onetrust.otpublishers.headless.cmp.ui.b.a(0, (uVar == null || (nVarT2 = uVar.t()) == null) ? null : nVarT2.b()));
        LinearLayout linearLayoutA = aVar.a();
        u uVar2 = this.i;
        linearLayoutA.setBackgroundColor(com.onetrust.otpublishers.headless.cmp.ui.b.a(0, (uVar2 == null || (nVarT = uVar2.t()) == null) ? null : nVarT.a()));
        final JSONObject jSONObject2 = (JSONObject) objectRef.element;
        ((RecyclerView.ViewHolder) aVar).itemView.setOnFocusChangeListener(new View.OnFocusChangeListener() { // from class: com.onetrust.otpublishers.headless.cmp.ui.tv.adapters.f$$ExternalSyntheticLambda0
            @Override // android.view.View.OnFocusChangeListener
            public final void onFocusChange(View view, boolean z) {
                f.a(this.f$0, jSONObject2, adapterPosition, aVar, view, z);
            }
        });
        ((RecyclerView.ViewHolder) aVar).itemView.setOnKeyListener(new View.OnKeyListener() { // from class: com.onetrust.otpublishers.headless.cmp.ui.tv.adapters.f$$ExternalSyntheticLambda1
            @Override // android.view.View.OnKeyListener
            public final boolean onKey(View view, int i, KeyEvent keyEvent) {
                return f.a(this.f$0, aVar, objectRef, view, i, keyEvent);
            }
        });
        if (com.onetrust.otpublishers.headless.accessibility.a.d(this.h)) {
            View view = ((RecyclerView.ViewHolder) aVar).itemView;
            Intrinsics.checkNotNullExpressionValue(view, "itemView");
            com.onetrust.otpublishers.headless.cmp.ui.helper.j.b(view, R$id.sdk_list_accessibility_focus_bridge_left);
            if (aVar.getAdapterPosition() == this.f.size() - 1) {
                if (!this.b) {
                    View view2 = ((RecyclerView.ViewHolder) aVar).itemView;
                    view2.setNextFocusDownId(view2.getId());
                } else {
                    ((RecyclerView.ViewHolder) aVar).itemView.setNextFocusDownId(R$id.sdk_list_accessibility_focus_bridge_down);
                }
                View view3 = ((RecyclerView.ViewHolder) aVar).itemView;
                view3.setNextFocusForwardId(view3.getId());
            }
            if (aVar.getAdapterPosition() == 0) {
                View view4 = ((RecyclerView.ViewHolder) aVar).itemView;
                H.c cVar = this.j;
                Integer numA = cVar != null ? cVar.a() : null;
                Intrinsics.checkNotNull(numA);
                view4.setNextFocusUpId(numA.intValue());
            }
        }
    }

    public static final void a(f fVar, JSONObject jSONObject, int i, a aVar, View view, boolean z) {
        n nVar;
        n nVar2;
        n nVar3;
        n nVar4;
        Intrinsics.checkNotNullParameter(fVar, "this$0");
        Intrinsics.checkNotNullParameter(jSONObject, "$finalSdkObj");
        Intrinsics.checkNotNullParameter(aVar, "$holder");
        String str = null;
        if (z) {
            H h = fVar.a;
            h.getClass();
            h.A = H.a.OTHER;
            h.Q = i;
            h.z = false;
            if (jSONObject != null) {
                h.a(jSONObject);
            }
            TextView textView = aVar.a;
            u uVar = fVar.i;
            textView.setTextColor(com.onetrust.otpublishers.headless.cmp.ui.b.a(0, (uVar == null || (nVar4 = uVar.O) == null) ? null : nVar4.d));
            LinearLayout linearLayout = aVar.b;
            u uVar2 = fVar.i;
            if (uVar2 != null && (nVar3 = uVar2.O) != null) {
                str = nVar3.c;
            }
            linearLayout.setBackgroundColor(com.onetrust.otpublishers.headless.cmp.ui.b.a(0, str));
            if (aVar.getAdapterPosition() == -1 || aVar.getAdapterPosition() == fVar.e) {
                return;
            }
            fVar.e = aVar.getAdapterPosition();
            return;
        }
        TextView textView2 = aVar.a;
        u uVar3 = fVar.i;
        textView2.setTextColor(com.onetrust.otpublishers.headless.cmp.ui.b.a(0, (uVar3 == null || (nVar2 = uVar3.O) == null) ? null : nVar2.b));
        LinearLayout linearLayout2 = aVar.b;
        u uVar4 = fVar.i;
        if (uVar4 != null && (nVar = uVar4.O) != null) {
            str = nVar.a;
        }
        linearLayout2.setBackgroundColor(com.onetrust.otpublishers.headless.cmp.ui.b.a(0, str));
    }

    public static final boolean a(f fVar, a aVar, Ref.ObjectRef objectRef, View view, int i, KeyEvent keyEvent) {
        n nVar;
        n nVar2;
        Intrinsics.checkNotNullParameter(fVar, "this$0");
        Intrinsics.checkNotNullParameter(aVar, "$holder");
        Intrinsics.checkNotNullParameter(objectRef, "$sdkObj");
        Intrinsics.checkNotNull(keyEvent);
        Button button = null;
        str = null;
        String str = null;
        Button button2 = null;
        Button button3 = null;
        Button button4 = null;
        if (com.onetrust.otpublishers.headless.cmp.ui.helper.h.a(i, keyEvent) == 22) {
            fVar.e = aVar.getAdapterPosition();
            if (!((JSONObject) objectRef.element).has("IS_EMPTY_OBJECT") || !((JSONObject) objectRef.element).optBoolean("IS_EMPTY_OBJECT") || !fVar.b) {
                H h = fVar.a;
                h.getClass();
                h.A = H.a.OTHER;
                h.z = true;
                F f = h.m;
                if (f != null) {
                    f.b(true);
                }
                TextView textView = aVar.a;
                u uVar = fVar.i;
                textView.setTextColor(com.onetrust.otpublishers.headless.cmp.ui.b.a(-7829368, (uVar == null || (nVar2 = uVar.O) == null) ? null : nVar2.f));
                LinearLayout linearLayout = aVar.b;
                u uVar2 = fVar.i;
                if (uVar2 != null && (nVar = uVar2.O) != null) {
                    str = nVar.e;
                }
                linearLayout.setBackgroundColor(com.onetrust.otpublishers.headless.cmp.ui.b.a(-16777216, str));
            }
            return true;
        }
        if (aVar.getAdapterPosition() == 0 && com.onetrust.otpublishers.headless.cmp.ui.helper.h.a(i, keyEvent) == 25) {
            H h2 = fVar.a;
            if (Intrinsics.areEqual(h2.w, "A_F")) {
                Button button5 = h2.q;
                if (button5 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("filterAlphabetAF");
                } else {
                    button2 = button5;
                }
                button2.requestFocus();
            } else if (Intrinsics.areEqual(h2.w, "G_L")) {
                Button button6 = h2.r;
                if (button6 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("filterAlphabetGL");
                } else {
                    button3 = button6;
                }
                button3.requestFocus();
            } else if (Intrinsics.areEqual(h2.w, "M_R")) {
                Button button7 = h2.s;
                if (button7 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("filterAlphabetMR");
                } else {
                    button4 = button7;
                }
                button4.requestFocus();
            } else if (Intrinsics.areEqual(h2.w, "S_Z")) {
                Button button8 = h2.t;
                if (button8 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("filterAlphabetSZ");
                } else {
                    button = button8;
                }
                button.requestFocus();
            }
            return true;
        }
        if (aVar.getAdapterPosition() == fVar.f.size() - 1 && com.onetrust.otpublishers.headless.cmp.ui.helper.h.a(i, keyEvent) == 26) {
            if (fVar.b) {
                fVar.a.c();
            } else {
                aVar.b.requestFocus();
            }
            return true;
        }
        if (com.onetrust.otpublishers.headless.cmp.ui.helper.h.a(i, keyEvent) != 23) {
            return false;
        }
        fVar.a.getClass();
        return true;
    }

    public final void a() {
        this.e = 0;
    }
}
