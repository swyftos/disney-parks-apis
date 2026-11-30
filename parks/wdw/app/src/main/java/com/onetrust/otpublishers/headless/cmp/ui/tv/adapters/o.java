package com.onetrust.otpublishers.headless.cmp.ui.tv.adapters;

import android.R;
import android.content.res.ColorStateList;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CheckBox;
import android.widget.CompoundButton;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.onetrust.otpublishers.headless.Internal.Log.OTLogger;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes5.dex */
@SourceDebugExtension({"SMAP\nOTCMPTVSDKFilterPurposesAdapter.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OTCMPTVSDKFilterPurposesAdapter.kt\ncom/onetrust/otpublishers/headless/cmp/ui/tv/adapters/OTCMPTVSDKFilterPurposesAdapter\n+ 2 Strings.kt\nkotlin/text/StringsKt__StringsKt\n*L\n1#1,206:1\n107#2:207\n79#2,22:208\n*S KotlinDebug\n*F\n+ 1 OTCMPTVSDKFilterPurposesAdapter.kt\ncom/onetrust/otpublishers/headless/cmp/ui/tv/adapters/OTCMPTVSDKFilterPurposesAdapter\n*L\n162#1:207\n162#1:208,22\n*E\n"})
public final class o extends RecyclerView.h<b> {
    public static final /* synthetic */ int f = 0;

    @NotNull
    public final JSONArray a;

    @NotNull
    public final String b;

    @NotNull
    public final com.onetrust.otpublishers.headless.cmp.ui.tv.fragments.f0 c;

    @NotNull
    public ArrayList<String> d;

    @Nullable
    public final com.onetrust.otpublishers.headless.UI.UIProperty.z e;

    public static final class a {
        public static final void a(com.onetrust.otpublishers.headless.cmp.ui.tv.fragments.f0 f0Var, ArrayList arrayList) {
            int i = o.f;
            f0Var.getClass();
            Intrinsics.checkNotNullParameter(arrayList, "updatedPurposes");
            if (arrayList != null) {
                f0Var.e = arrayList;
            }
        }
    }

    public static final class b extends RecyclerView.g0 {

        @NotNull
        public final TextView a;

        @NotNull
        public final CheckBox b;

        @NotNull
        public final LinearLayout c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(@NotNull View view) {
            super(view);
            Intrinsics.checkNotNullParameter(view, "itemView");
            View viewFindViewById = view.findViewById(mi0.d.ot_tv_filter_purpose);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
            this.a = (TextView) viewFindViewById;
            View viewFindViewById2 = view.findViewById(mi0.d.ot_tv_filter_item_cb);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
            this.b = (CheckBox) viewFindViewById2;
            View viewFindViewById3 = view.findViewById(mi0.d.ot_tv_filter_item_card);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById3, "findViewById(...)");
            this.c = (LinearLayout) viewFindViewById3;
        }

        @NotNull
        public final LinearLayout c() {
            return this.c;
        }

        @NotNull
        public final CheckBox d() {
            return this.b;
        }

        @NotNull
        public final TextView e() {
            return this.a;
        }
    }

    public o(@NotNull JSONArray jSONArray, @NotNull String str, @NotNull ArrayList arrayList, @NotNull com.onetrust.otpublishers.headless.cmp.ui.tv.fragments.f0 f0Var, @NotNull com.onetrust.otpublishers.headless.UI.UIProperty.z zVar) {
        Intrinsics.checkNotNullParameter(jSONArray, "filterItems");
        Intrinsics.checkNotNullParameter(str, "pcTextColor");
        Intrinsics.checkNotNullParameter(arrayList, "selectedMap");
        Intrinsics.checkNotNullParameter(f0Var, "itemListener");
        Intrinsics.checkNotNullParameter(zVar, "pcProperty");
        this.a = jSONArray;
        this.b = str;
        this.c = f0Var;
        new ArrayList();
        this.d = arrayList;
        this.e = zVar;
    }

    public static void b0(CheckBox checkBox, int i) {
        checkBox.setButtonTintList(new ColorStateList(new int[][]{new int[]{R.attr.state_checked}, new int[0]}, new int[]{i, i}));
    }

    public static final void d0(b bVar, o oVar, String str, View view, boolean z) {
        com.onetrust.otpublishers.headless.UI.UIProperty.h hVar;
        com.onetrust.otpublishers.headless.UI.UIProperty.h hVar2;
        com.onetrust.otpublishers.headless.UI.UIProperty.h hVar3;
        Intrinsics.checkNotNullParameter(bVar, "$holder");
        Intrinsics.checkNotNullParameter(oVar, "this$0");
        if (!z) {
            bVar.b.setImportantForAccessibility(2);
            bVar.c.setBackgroundColor(com.onetrust.otpublishers.headless.cmp.ui.b.b(0, str));
            bVar.a.setTextColor(com.onetrust.otpublishers.headless.cmp.ui.b.b(0, oVar.b));
            b0(bVar.b, com.onetrust.otpublishers.headless.cmp.ui.b.b(0, oVar.b));
            return;
        }
        bVar.b.setImportantForAccessibility(1);
        LinearLayout linearLayout = bVar.c;
        com.onetrust.otpublishers.headless.UI.UIProperty.z zVar = oVar.e;
        String str2 = null;
        linearLayout.setBackgroundColor(com.onetrust.otpublishers.headless.cmp.ui.b.b(0, (zVar == null || (hVar3 = zVar.N) == null) ? null : hVar3.i));
        TextView textView = bVar.a;
        com.onetrust.otpublishers.headless.UI.UIProperty.z zVar2 = oVar.e;
        textView.setTextColor(com.onetrust.otpublishers.headless.cmp.ui.b.b(0, (zVar2 == null || (hVar2 = zVar2.N) == null) ? null : hVar2.j));
        CheckBox checkBox = bVar.b;
        com.onetrust.otpublishers.headless.UI.UIProperty.z zVar3 = oVar.e;
        if (zVar3 != null && (hVar = zVar3.N) != null) {
            str2 = hVar.j;
        }
        b0(checkBox, com.onetrust.otpublishers.headless.cmp.ui.b.b(0, str2));
    }

    public static final void e0(b bVar, o oVar, String str, CompoundButton compoundButton, boolean z) {
        Intrinsics.checkNotNullParameter(bVar, "$holder");
        Intrinsics.checkNotNullParameter(oVar, "this$0");
        if (!bVar.d().isChecked()) {
            oVar.d.remove(str);
            a.a(oVar.c, oVar.d);
            OTLogger.h("OneTrust", "Purposes Removed : " + str);
            return;
        }
        if (oVar.d.contains(str)) {
            return;
        }
        oVar.d.add(str);
        a.a(oVar.c, oVar.d);
        OTLogger.h("OneTrust", "Purposes Added : " + str);
    }

    public static final boolean f0(b bVar, View view, int i, KeyEvent keyEvent) {
        Intrinsics.checkNotNullParameter(bVar, "$holder");
        Intrinsics.checkNotNullParameter(keyEvent, "event");
        if (com.onetrust.otpublishers.headless.UI.Helper.j.a(i, keyEvent) != 21) {
            return false;
        }
        CheckBox checkBox = bVar.b;
        checkBox.setChecked(!checkBox.isChecked());
        return false;
    }

    public final void c0(@NotNull final b bVar) {
        Intrinsics.checkNotNullParameter(bVar, "holder");
        boolean z = false;
        bVar.setIsRecyclable(false);
        try {
            JSONObject jSONObject = this.a.getJSONObject(bVar.getAdapterPosition());
            bVar.e().setText(jSONObject.optString("GroupName"));
            final String strOptString = jSONObject.optString("CustomGroupId", "");
            Intrinsics.checkNotNull(strOptString);
            int size = this.d.size();
            for (int i = 0; i < size; i++) {
                String str = this.d.get(i);
                Intrinsics.checkNotNullExpressionValue(str, "get(...)");
                String str2 = str;
                int length = str2.length() - 1;
                int i2 = 0;
                boolean z2 = false;
                while (i2 <= length) {
                    boolean z3 = Intrinsics.compare(str2.charAt(!z2 ? i2 : length), 32) <= 0;
                    if (z2) {
                        if (!z3) {
                            break;
                        } else {
                            length--;
                        }
                    } else if (z3) {
                        i2++;
                    } else {
                        z2 = true;
                    }
                }
                if (Intrinsics.areEqual(str2.subSequence(i2, length + 1).toString(), strOptString)) {
                    z = true;
                    break;
                }
            }
            bVar.d().setChecked(z);
            com.onetrust.otpublishers.headless.UI.UIProperty.z zVar = this.e;
            final String strQ = zVar != null ? zVar.q() : null;
            bVar.c().setBackgroundColor(com.onetrust.otpublishers.headless.cmp.ui.b.b(-16777216, strQ));
            bVar.e().setTextColor(com.onetrust.otpublishers.headless.cmp.ui.b.b(-7829368, this.b));
            b0(bVar.d(), com.onetrust.otpublishers.headless.cmp.ui.b.b(-7829368, this.b));
            bVar.c().setOnFocusChangeListener(new View.OnFocusChangeListener() { // from class: com.onetrust.otpublishers.headless.cmp.ui.tv.adapters.l
                @Override // android.view.View.OnFocusChangeListener
                public final void onFocusChange(View view, boolean z4) {
                    o.d0(bVar, this, strQ, view, z4);
                }
            });
            bVar.c().setOnKeyListener(new View.OnKeyListener() { // from class: com.onetrust.otpublishers.headless.cmp.ui.tv.adapters.m
                @Override // android.view.View.OnKeyListener
                public final boolean onKey(View view, int i3, KeyEvent keyEvent) {
                    return o.f0(bVar, view, i3, keyEvent);
                }
            });
            bVar.c().setAccessibilityDelegate(new p(bVar));
            bVar.d().setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() { // from class: com.onetrust.otpublishers.headless.cmp.ui.tv.adapters.n
                @Override // android.widget.CompoundButton.OnCheckedChangeListener
                public final void onCheckedChanged(CompoundButton compoundButton, boolean z4) {
                    o.e0(bVar, this, strOptString, compoundButton, z4);
                }
            });
        } catch (JSONException e) {
            OTLogger.g("OneTrust", "error while parsing " + e.getMessage());
        }
    }

    public final int getItemCount() {
        return this.a.length();
    }

    public final /* bridge */ /* synthetic */ void onBindViewHolder(RecyclerView.g0 g0Var, int i) {
        c0((b) g0Var);
    }

    public final RecyclerView.g0 onCreateViewHolder(ViewGroup viewGroup, int i) {
        Intrinsics.checkNotNullParameter(viewGroup, "parent");
        View viewInflate = LayoutInflater.from(viewGroup.getContext()).inflate(mi0.e.ot_tv_purpose_filter_item, viewGroup, false);
        Intrinsics.checkNotNullExpressionValue(viewInflate, "inflate(...)");
        return new b(viewInflate);
    }
}
