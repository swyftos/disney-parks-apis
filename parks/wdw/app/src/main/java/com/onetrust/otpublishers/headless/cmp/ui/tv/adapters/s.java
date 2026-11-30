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
import androidx.recyclerview.widget.RecyclerView;
import com.onetrust.otpublishers.headless.Internal.Log.OTLogger;
import com.onetrust.otpublishers.headless.cmp.ui.tv.fragments.a1;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.Locale;
import java.util.regex.Pattern;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes5.dex */
@SourceDebugExtension({"SMAP\nOTCMPTVSDKListAdapter.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OTCMPTVSDKListAdapter.kt\ncom/onetrust/otpublishers/headless/cmp/ui/tv/adapters/OTCMPTVSDKListAdapter\n+ 2 Strings.kt\nkotlin/text/StringsKt__StringsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,283:1\n107#2:284\n79#2,22:285\n1#3:307\n*S KotlinDebug\n*F\n+ 1 OTCMPTVSDKListAdapter.kt\ncom/onetrust/otpublishers/headless/cmp/ui/tv/adapters/OTCMPTVSDKListAdapter\n*L\n113#1:284\n113#1:285,22\n*E\n"})
public final class s extends RecyclerView.h<a> {

    @NotNull
    public static final Pattern i;

    @NotNull
    public static final Pattern j;

    @NotNull
    public static final Pattern k;

    @NotNull
    public static final Pattern l;

    @NotNull
    public final a1 a;

    @NotNull
    public final JSONArray b;

    @Nullable
    public ArrayList c;
    public int d;

    @NotNull
    public ArrayList<JSONObject> e;

    @Nullable
    public ArrayList<String> f;

    @NotNull
    public final androidx.fragment.app.r g;

    @Nullable
    public final com.onetrust.otpublishers.headless.UI.UIProperty.z h;

    public static final class a extends RecyclerView.g0 {

        @NotNull
        public final TextView a;

        @NotNull
        public final LinearLayout b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(@NotNull View view) {
            super(view);
            Intrinsics.checkNotNullParameter(view, "itemView");
            View viewFindViewById = view.findViewById(mi0.d.tv_grp_name);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
            this.a = (TextView) viewFindViewById;
            View viewFindViewById2 = view.findViewById(mi0.d.tv_grp_layout);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
            this.b = (LinearLayout) viewFindViewById2;
        }

        @NotNull
        public final LinearLayout c() {
            return this.b;
        }

        @NotNull
        public final TextView d() {
            return this.a;
        }
    }

    public static final class b implements Comparator<JSONObject> {
        public static int a(@NotNull JSONObject jSONObject, @NotNull JSONObject jSONObject2) {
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
                    OTLogger.g("TVSdkList", "error while sorting VL json object lists,err : " + e);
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

    /* JADX WARN: Code duplicated, block: B:10:0x0089  */
    /* JADX WARN: Code duplicated, block: B:12:0x008d  */
    /* JADX WARN: Code duplicated, block: B:13:0x0093  */
    /* JADX WARN: Code duplicated, block: B:16:0x00a4  */
    /* JADX WARN: Code duplicated, block: B:17:0x00b0  */
    public s(@NotNull androidx.fragment.app.r rVar, @NotNull a1 a1Var, @Nullable ArrayList arrayList, @NotNull com.onetrust.otpublishers.headless.UI.UIProperty.z zVar) {
        com.onetrust.otpublishers.headless.Internal.Preferences.e eVar;
        com.onetrust.otpublishers.headless.Internal.Preferences.a aVar;
        com.onetrust.otpublishers.headless.Internal.Preferences.h hVar;
        Intrinsics.checkNotNullParameter(rVar, "context");
        Intrinsics.checkNotNullParameter(a1Var, "mListener");
        Intrinsics.checkNotNullParameter(zVar, "pcProperty");
        this.a = a1Var;
        this.c = new ArrayList();
        this.e = new ArrayList<>();
        this.c = arrayList;
        this.g = rVar;
        Intrinsics.checkNotNullParameter(rVar, "ctx");
        new JSONObject();
        new JSONObject();
        Intrinsics.checkNotNull(rVar);
        boolean z = false;
        SharedPreferences sharedPreferences = rVar.getSharedPreferences("com.onetrust.otpublishers.headless.preference.OT_CMP_DEFAULT_USER", 0);
        boolean z2 = com.onetrust.otpublishers.headless.cmp.h.a;
        if (z2) {
            if (com.onetrust.otpublishers.headless.Internal.Helper.a0.a(Boolean.FALSE, (z2 ? new com.onetrust.otpublishers.headless.Internal.Preferences.e((Context) rVar, ".OT_CMP_DEFAULT_USER", 0) : new com.onetrust.otpublishers.headless.Internal.Preferences.e((Context) rVar, "OTT_DEFAULT_USER", 0)).b(), "OT_ENABLE_MULTI_PROFILE")) {
                String string = sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", "");
                OTLogger.a("OTCMP", 3, "activeprofileId = " + string);
                aVar = new com.onetrust.otpublishers.headless.Internal.Preferences.a(rVar, sharedPreferences, string);
                z = true;
                hVar = null;
            } else {
                if (com.onetrust.otpublishers.headless.cmp.h.a) {
                    eVar = new com.onetrust.otpublishers.headless.Internal.Preferences.e((Context) rVar, ".OT_CMP_DEFAULT_USER", 0);
                } else {
                    eVar = new com.onetrust.otpublishers.headless.Internal.Preferences.e((Context) rVar, "OTT_DEFAULT_USER", 0);
                }
                if (com.onetrust.otpublishers.headless.Internal.Helper.a0.a(Boolean.FALSE, eVar.b(), "OT_ENABLE_MULTI_PROFILE")) {
                    hVar = new com.onetrust.otpublishers.headless.Internal.Preferences.h(rVar, sharedPreferences, sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", ""));
                    z = true;
                    aVar = null;
                } else {
                    aVar = null;
                    hVar = null;
                }
            }
        } else {
            if (com.onetrust.otpublishers.headless.cmp.h.a) {
                eVar = new com.onetrust.otpublishers.headless.Internal.Preferences.e((Context) rVar, ".OT_CMP_DEFAULT_USER", 0);
            } else {
                eVar = new com.onetrust.otpublishers.headless.Internal.Preferences.e((Context) rVar, "OTT_DEFAULT_USER", 0);
            }
            if (com.onetrust.otpublishers.headless.Internal.Helper.a0.a(Boolean.FALSE, eVar.b(), "OT_ENABLE_MULTI_PROFILE")) {
                hVar = new com.onetrust.otpublishers.headless.Internal.Preferences.h(rVar, sharedPreferences, sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", ""));
                z = true;
                aVar = null;
            } else {
                aVar = null;
                hVar = null;
            }
        }
        if (com.onetrust.otpublishers.headless.cmp.h.a && z) {
            sharedPreferences = aVar;
        } else if (z) {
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
        this.h = zVar;
    }

    public static final void d0(s sVar, JSONObject jSONObject, int i2, a aVar, View view, boolean z) {
        com.onetrust.otpublishers.headless.UI.UIProperty.s sVar2;
        com.onetrust.otpublishers.headless.UI.UIProperty.s sVar3;
        com.onetrust.otpublishers.headless.UI.UIProperty.s sVar4;
        com.onetrust.otpublishers.headless.UI.UIProperty.s sVar5;
        Intrinsics.checkNotNullParameter(sVar, "this$0");
        Intrinsics.checkNotNullParameter(jSONObject, "$finalSdkObj");
        Intrinsics.checkNotNullParameter(aVar, "$holder");
        String str = null;
        if (!z) {
            TextView textView = aVar.a;
            com.onetrust.otpublishers.headless.UI.UIProperty.z zVar = sVar.h;
            textView.setTextColor(com.onetrust.otpublishers.headless.cmp.ui.b.b(0, (zVar == null || (sVar3 = zVar.Q) == null) ? null : sVar3.b));
            LinearLayout linearLayout = aVar.b;
            com.onetrust.otpublishers.headless.UI.UIProperty.z zVar2 = sVar.h;
            if (zVar2 != null && (sVar2 = zVar2.Q) != null) {
                str = sVar2.a;
            }
            linearLayout.setBackgroundColor(com.onetrust.otpublishers.headless.cmp.ui.b.b(0, str));
            return;
        }
        a1 a1Var = sVar.a;
        a1Var.F = i2;
        a1Var.w = false;
        if (jSONObject != null) {
            a1Var.t0(jSONObject);
        }
        TextView textView2 = aVar.a;
        com.onetrust.otpublishers.headless.UI.UIProperty.z zVar3 = sVar.h;
        textView2.setTextColor(com.onetrust.otpublishers.headless.cmp.ui.b.b(0, (zVar3 == null || (sVar5 = zVar3.Q) == null) ? null : sVar5.d));
        LinearLayout linearLayout2 = aVar.b;
        com.onetrust.otpublishers.headless.UI.UIProperty.z zVar4 = sVar.h;
        if (zVar4 != null && (sVar4 = zVar4.Q) != null) {
            str = sVar4.c;
        }
        linearLayout2.setBackgroundColor(com.onetrust.otpublishers.headless.cmp.ui.b.b(0, str));
        if (aVar.getAdapterPosition() == -1 || aVar.getAdapterPosition() == sVar.d) {
            return;
        }
        sVar.d = aVar.getAdapterPosition();
    }

    public static final boolean f0(s sVar, a aVar, View view, int i2, KeyEvent keyEvent) {
        com.onetrust.otpublishers.headless.UI.UIProperty.s sVar2;
        com.onetrust.otpublishers.headless.UI.UIProperty.s sVar3;
        Intrinsics.checkNotNullParameter(sVar, "this$0");
        Intrinsics.checkNotNullParameter(aVar, "$holder");
        Intrinsics.checkNotNull(keyEvent);
        Button button = null;
        str = null;
        String str = null;
        Button button2 = null;
        Button button3 = null;
        Button button4 = null;
        if (com.onetrust.otpublishers.headless.UI.Helper.j.a(i2, keyEvent) == 22) {
            sVar.d = aVar.getAdapterPosition();
            a1 a1Var = sVar.a;
            a1Var.w = true;
            com.onetrust.otpublishers.headless.cmp.ui.tv.fragments.c0 c0Var = a1Var.j;
            if (c0Var != null) {
                c0Var.l0();
            }
            Button button5 = a1Var.m;
            if (button5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("btnSdkListReject");
                button5 = null;
            }
            button5.clearFocus();
            Button button6 = a1Var.l;
            if (button6 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("btnSdkListAccept");
                button6 = null;
            }
            button6.clearFocus();
            Button button7 = a1Var.k;
            if (button7 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("btnSdkListConfirm");
                button7 = null;
            }
            button7.clearFocus();
            TextView textView = aVar.a;
            com.onetrust.otpublishers.headless.UI.UIProperty.z zVar = sVar.h;
            textView.setTextColor(com.onetrust.otpublishers.headless.cmp.ui.b.b(-7829368, (zVar == null || (sVar3 = zVar.Q) == null) ? null : sVar3.f));
            LinearLayout linearLayout = aVar.b;
            com.onetrust.otpublishers.headless.UI.UIProperty.z zVar2 = sVar.h;
            if (zVar2 != null && (sVar2 = zVar2.Q) != null) {
                str = sVar2.e;
            }
            linearLayout.setBackgroundColor(com.onetrust.otpublishers.headless.cmp.ui.b.b(-16777216, str));
            return true;
        }
        if (aVar.getAdapterPosition() != 0 || com.onetrust.otpublishers.headless.UI.Helper.j.a(i2, keyEvent) != 25) {
            if (aVar.getAdapterPosition() == sVar.e.size() - 1 && com.onetrust.otpublishers.headless.UI.Helper.j.a(i2, keyEvent) == 26) {
                aVar.b.requestFocus();
                return true;
            }
            if (com.onetrust.otpublishers.headless.UI.Helper.j.a(i2, keyEvent) != 23) {
                return false;
            }
            sVar.a.getClass();
            return true;
        }
        a1 a1Var2 = sVar.a;
        if (Intrinsics.areEqual(a1Var2.t, "A_F")) {
            Button button8 = a1Var2.n;
            if (button8 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("filterAlphabetAF");
            } else {
                button2 = button8;
            }
            button2.requestFocus();
        } else if (Intrinsics.areEqual(a1Var2.t, "G_L")) {
            Button button9 = a1Var2.o;
            if (button9 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("filterAlphabetGL");
            } else {
                button3 = button9;
            }
            button3.requestFocus();
        } else if (Intrinsics.areEqual(a1Var2.t, "M_R")) {
            Button button10 = a1Var2.p;
            if (button10 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("filterAlphabetMR");
            } else {
                button4 = button10;
            }
            button4.requestFocus();
        } else if (Intrinsics.areEqual(a1Var2.t, "S_Z")) {
            Button button11 = a1Var2.q;
            if (button11 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("filterAlphabetSZ");
            } else {
                button = button11;
            }
            button.requestFocus();
        }
        return true;
    }

    public final void b0() {
        this.d = 0;
    }

    public final void c0(@NotNull final a aVar) {
        com.onetrust.otpublishers.headless.UI.UIProperty.s sVarF;
        com.onetrust.otpublishers.headless.UI.UIProperty.s sVarF2;
        JSONObject jSONObject;
        JSONException e;
        Intrinsics.checkNotNullParameter(aVar, "holder");
        final int adapterPosition = aVar.getAdapterPosition();
        OTLogger.i("TVSdkList", "filtered sdks count " + this.e.size());
        final JSONObject jSONObject2 = new JSONObject();
        if (this.e != null) {
            try {
                aVar.setIsRecyclable(false);
                JSONObject jSONObject3 = this.e.get(adapterPosition);
                Intrinsics.checkNotNullExpressionValue(jSONObject3, "get(...)");
                jSONObject = jSONObject3;
                try {
                    com.onetrust.otpublishers.headless.UI.Helper.m.z(aVar.c().getContext(), aVar.d(), jSONObject.getString("Name"));
                } catch (JSONException e2) {
                    e = e2;
                    OTLogger.g("OneTrust", "exception thrown when rendering SDKs, err : " + e.getMessage());
                }
            } catch (JSONException e3) {
                jSONObject = jSONObject2;
                e = e3;
            }
            jSONObject2 = jSONObject;
        }
        TextView textViewD = aVar.d();
        com.onetrust.otpublishers.headless.UI.UIProperty.z zVar = this.h;
        String strA = null;
        textViewD.setTextColor(com.onetrust.otpublishers.headless.cmp.ui.b.b(0, (zVar == null || (sVarF2 = zVar.F()) == null) ? null : sVarF2.b()));
        LinearLayout linearLayoutC = aVar.c();
        com.onetrust.otpublishers.headless.UI.UIProperty.z zVar2 = this.h;
        if (zVar2 != null && (sVarF = zVar2.F()) != null) {
            strA = sVarF.a();
        }
        linearLayoutC.setBackgroundColor(com.onetrust.otpublishers.headless.cmp.ui.b.b(0, strA));
        ((RecyclerView.g0) aVar).itemView.setOnFocusChangeListener(new View.OnFocusChangeListener() { // from class: com.onetrust.otpublishers.headless.cmp.ui.tv.adapters.q
            @Override // android.view.View.OnFocusChangeListener
            public final void onFocusChange(View view, boolean z) {
                s.d0(this.a, jSONObject2, adapterPosition, aVar, view, z);
            }
        });
        ((RecyclerView.g0) aVar).itemView.setOnKeyListener(new View.OnKeyListener() { // from class: com.onetrust.otpublishers.headless.cmp.ui.tv.adapters.r
            @Override // android.view.View.OnKeyListener
            public final boolean onKey(View view, int i2, KeyEvent keyEvent) {
                return s.f0(this.a, aVar, view, i2, keyEvent);
            }
        });
        if (com.onetrust.otpublishers.headless.accessibility.d.m(this.g)) {
            ((RecyclerView.g0) aVar).itemView.setNextFocusRightId(mi0.d.sdk_list_accessibility_focus_bridge_left);
            if (aVar.getAdapterPosition() == this.e.size() - 1) {
                View view = ((RecyclerView.g0) aVar).itemView;
                view.setNextFocusDownId(view.getId());
                View view2 = ((RecyclerView.g0) aVar).itemView;
                view2.setNextFocusForwardId(view2.getId());
            }
            if (aVar.getAdapterPosition() == 0) {
                ((RecyclerView.g0) aVar).itemView.setNextFocusUpId(mi0.d.sdk_list_filter_accessibility_focus_bridge);
            }
        }
    }

    public final void e0(ArrayList arrayList, JSONObject jSONObject) throws JSONException {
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

    @NotNull
    public final ArrayList<JSONObject> g0() {
        JSONArray jSONArray;
        ArrayList arrayList = this.c;
        if (arrayList != null) {
            new com.onetrust.otpublishers.headless.Internal.Helper.f0(this.g);
            jSONArray = com.onetrust.otpublishers.headless.Internal.Helper.f0.a(arrayList, this.b);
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
        if (com.onetrust.otpublishers.headless.Internal.a.c(jSONArray)) {
            OTLogger.g("TVSdkList", "setSDKListData: Empty data found for SDKs");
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
                    e0(arrayList3, jSONObject);
                } else {
                    this.e.add(jSONObject);
                }
            } catch (JSONException e) {
                OTLogger.g("TVSdkList", "error while constructing SDK List json object lists,err : " + e);
            }
        }
        Collections.sort(this.e, new b());
        return this.e;
    }

    public final int getItemCount() {
        return this.e.size();
    }

    public final /* bridge */ /* synthetic */ void onBindViewHolder(RecyclerView.g0 g0Var, int i2) {
        c0((a) g0Var);
    }

    public final RecyclerView.g0 onCreateViewHolder(ViewGroup viewGroup, int i2) {
        Intrinsics.checkNotNullParameter(viewGroup, "parent");
        View viewInflate = LayoutInflater.from(viewGroup.getContext()).inflate(mi0.e.ot_pc_list_item_tv_wcag, viewGroup, false);
        Intrinsics.checkNotNullExpressionValue(viewInflate, "inflate(...)");
        return new a(viewInflate);
    }

    public final void onViewAttachedToWindow(RecyclerView.g0 g0Var) {
        a aVar = (a) g0Var;
        Intrinsics.checkNotNullParameter(aVar, "holder");
        super.onViewAttachedToWindow(aVar);
        if (aVar.getAdapterPosition() == this.d) {
            ((RecyclerView.g0) aVar).itemView.requestFocus();
        }
    }
}
