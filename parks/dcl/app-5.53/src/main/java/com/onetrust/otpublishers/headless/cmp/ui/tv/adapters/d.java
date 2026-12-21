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
import com.inmobile.MMEConstants;
import com.onetrust.otpublishers.headless.Internal.Log.OTLogger;
import com.onetrust.otpublishers.headless.R$id;
import com.onetrust.otpublishers.headless.R$layout;
import com.onetrust.otpublishers.headless.cmp.ui.tv.fragments.G;
import com.onetrust.otpublishers.headless.cmp.ui.uiproperty.C0150c;
import com.onetrust.otpublishers.headless.cmp.ui.uiproperty.u;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes6.dex */
@SourceDebugExtension({"SMAP\nOTCMPTVSDKFilterPurposesAdapter.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OTCMPTVSDKFilterPurposesAdapter.kt\ncom/onetrust/otpublishers/headless/cmp/ui/tv/adapters/OTCMPTVSDKFilterPurposesAdapter\n+ 2 Strings.kt\nkotlin/text/StringsKt__StringsKt\n*L\n1#1,205:1\n107#2:206\n79#2,22:207\n*S KotlinDebug\n*F\n+ 1 OTCMPTVSDKFilterPurposesAdapter.kt\ncom/onetrust/otpublishers/headless/cmp/ui/tv/adapters/OTCMPTVSDKFilterPurposesAdapter\n*L\n161#1:206\n161#1:207,22\n*E\n"})
public final class d extends RecyclerView.Adapter<b> {
    public static final /* synthetic */ int $r8$clinit = 0;
    public final JSONArray a;
    public final String b;
    public final G c;
    public ArrayList<String> d;
    public final u e;

    public static final class a {
        public static final void a(G g, ArrayList arrayList) {
            int i = d.$r8$clinit;
            g.getClass();
            Intrinsics.checkNotNullParameter(arrayList, "updatedPurposes");
            if (arrayList != null) {
                g.e = arrayList;
            }
        }
    }

    public static final class b extends RecyclerView.ViewHolder {
        public final TextView a;
        public final CheckBox b;
        public final LinearLayout c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(View view) {
            super(view);
            Intrinsics.checkNotNullParameter(view, "itemView");
            View viewFindViewById = view.findViewById(R$id.ot_tv_filter_purpose);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
            this.a = (TextView) viewFindViewById;
            View viewFindViewById2 = view.findViewById(R$id.ot_tv_filter_item_cb);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
            this.b = (CheckBox) viewFindViewById2;
            View viewFindViewById3 = view.findViewById(R$id.ot_tv_filter_item_card);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById3, "findViewById(...)");
            this.c = (LinearLayout) viewFindViewById3;
        }

        public final LinearLayout a() {
            return this.c;
        }

        public final CheckBox b() {
            return this.b;
        }

        public final TextView c() {
            return this.a;
        }
    }

    public d(JSONArray jSONArray, String str, ArrayList arrayList, G g, u uVar) {
        Intrinsics.checkNotNullParameter(jSONArray, "filterItems");
        Intrinsics.checkNotNullParameter(str, "pcTextColor");
        Intrinsics.checkNotNullParameter(arrayList, "selectedMap");
        Intrinsics.checkNotNullParameter(g, "itemListener");
        Intrinsics.checkNotNullParameter(uVar, "pcProperty");
        this.a = jSONArray;
        this.b = str;
        this.c = g;
        new ArrayList();
        this.d = arrayList;
        this.e = uVar;
    }

    public final void a(final b bVar) {
        Intrinsics.checkNotNullParameter(bVar, "holder");
        boolean z = false;
        bVar.setIsRecyclable(false);
        try {
            JSONObject jSONObject = this.a.getJSONObject(bVar.getAdapterPosition());
            bVar.c().setText(jSONObject.optString("GroupName"));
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
            bVar.b().setChecked(z);
            u uVar = this.e;
            final String strD = uVar != null ? uVar.d() : null;
            bVar.a().setBackgroundColor(com.onetrust.otpublishers.headless.cmp.ui.b.a(-16777216, strD));
            bVar.c().setTextColor(com.onetrust.otpublishers.headless.cmp.ui.b.a(-7829368, this.b));
            a(bVar.b(), com.onetrust.otpublishers.headless.cmp.ui.b.a(-7829368, this.b));
            bVar.a().setOnFocusChangeListener(new View.OnFocusChangeListener() { // from class: com.onetrust.otpublishers.headless.cmp.ui.tv.adapters.d$$ExternalSyntheticLambda0
                @Override // android.view.View.OnFocusChangeListener
                public final void onFocusChange(View view, boolean z4) {
                    d.a(bVar, this, strD, view, z4);
                }
            });
            bVar.a().setOnKeyListener(new View.OnKeyListener() { // from class: com.onetrust.otpublishers.headless.cmp.ui.tv.adapters.d$$ExternalSyntheticLambda1
                @Override // android.view.View.OnKeyListener
                public final boolean onKey(View view, int i3, KeyEvent keyEvent) {
                    return d.a(bVar, view, i3, keyEvent);
                }
            });
            bVar.a().setAccessibilityDelegate(new e(bVar));
            bVar.b().setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() { // from class: com.onetrust.otpublishers.headless.cmp.ui.tv.adapters.d$$ExternalSyntheticLambda2
                @Override // android.widget.CompoundButton.OnCheckedChangeListener
                public final void onCheckedChanged(CompoundButton compoundButton, boolean z4) {
                    d.a(bVar, this, strOptString, compoundButton, z4);
                }
            });
        } catch (JSONException e) {
            OTLogger.c("OneTrust", "error while parsing " + e.getMessage());
        }
    }

    public final int getItemCount() {
        return this.a.length();
    }

    public final /* bridge */ /* synthetic */ void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
        a((b) viewHolder);
    }

    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup viewGroup, int i) {
        Intrinsics.checkNotNullParameter(viewGroup, "parent");
        View viewInflate = LayoutInflater.from(viewGroup.getContext()).inflate(R$layout.ot_tv_purpose_filter_item, viewGroup, false);
        Intrinsics.checkNotNullExpressionValue(viewInflate, "inflate(...)");
        return new b(viewInflate);
    }

    public static final boolean a(b bVar, View view, int i, KeyEvent keyEvent) {
        Intrinsics.checkNotNullParameter(bVar, "$holder");
        Intrinsics.checkNotNullParameter(keyEvent, MMEConstants.CUSTOM_INFO_LOG);
        if (com.onetrust.otpublishers.headless.cmp.ui.helper.h.a(i, keyEvent) != 21) {
            return false;
        }
        CheckBox checkBox = bVar.b;
        checkBox.setChecked(!checkBox.isChecked());
        return false;
    }

    public static final void a(b bVar, d dVar, String str, CompoundButton compoundButton, boolean z) {
        Intrinsics.checkNotNullParameter(bVar, "$holder");
        Intrinsics.checkNotNullParameter(dVar, "this$0");
        if (bVar.b().isChecked()) {
            if (dVar.d.contains(str)) {
                return;
            }
            dVar.d.add(str);
            a.a(dVar.c, dVar.d);
            OTLogger.d("OneTrust", "Purposes Added : " + str);
            return;
        }
        dVar.d.remove(str);
        a.a(dVar.c, dVar.d);
        OTLogger.d("OneTrust", "Purposes Removed : " + str);
    }

    public static final void a(b bVar, d dVar, String str, View view, boolean z) {
        C0150c c0150c;
        C0150c c0150c2;
        C0150c c0150c3;
        Intrinsics.checkNotNullParameter(bVar, "$holder");
        Intrinsics.checkNotNullParameter(dVar, "this$0");
        if (z) {
            bVar.b.setImportantForAccessibility(1);
            LinearLayout linearLayout = bVar.c;
            u uVar = dVar.e;
            String str2 = null;
            linearLayout.setBackgroundColor(com.onetrust.otpublishers.headless.cmp.ui.b.a(0, (uVar == null || (c0150c3 = uVar.L) == null) ? null : c0150c3.i));
            TextView textView = bVar.a;
            u uVar2 = dVar.e;
            textView.setTextColor(com.onetrust.otpublishers.headless.cmp.ui.b.a(0, (uVar2 == null || (c0150c2 = uVar2.L) == null) ? null : c0150c2.j));
            CheckBox checkBox = bVar.b;
            u uVar3 = dVar.e;
            if (uVar3 != null && (c0150c = uVar3.L) != null) {
                str2 = c0150c.j;
            }
            a(checkBox, com.onetrust.otpublishers.headless.cmp.ui.b.a(0, str2));
            return;
        }
        bVar.b.setImportantForAccessibility(2);
        bVar.c.setBackgroundColor(com.onetrust.otpublishers.headless.cmp.ui.b.a(0, str));
        bVar.a.setTextColor(com.onetrust.otpublishers.headless.cmp.ui.b.a(0, dVar.b));
        a(bVar.b, com.onetrust.otpublishers.headless.cmp.ui.b.a(0, dVar.b));
    }

    public static void a(CheckBox checkBox, int i) {
        checkBox.setButtonTintList(new ColorStateList(new int[][]{new int[]{R.attr.state_checked}, new int[0]}, new int[]{i, i}));
    }
}
