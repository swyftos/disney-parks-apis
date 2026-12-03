package jp.tokyodisneyresort.portalapp.ui.main.list;

import U7.C1939o0;
import android.app.Dialog;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import android.widget.ImageButton;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import jp.tokyodisneyresort.portalapp.R;
import n0.e0;
import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;
import p032kotlin.Metadata;
import p032kotlin.collections.C1321q;
import p032kotlin.jvm.internal.C1338k;
import p032kotlin.jvm.internal.C1346t;
import p079za.G;
import x7.p4;

/* JADX INFO: compiled from: SortMenuDialogFragment.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\n\u0018\u0000 %2\u00020\u0001:\u0001&B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J%\u0010\t\u001a\u00020\b2\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\u0006\u0010\u0007\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\t\u0010\nJ\u0019\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0016¢\u0006\u0004\b\u000e\u0010\u000fR\u001b\u0010\u0015\u001a\u00020\u00108BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014R!\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0016\u0010\u0012\u001a\u0004\b\u0017\u0010\u0018R\u001b\u0010\u0007\u001a\u00020\u00058BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0019\u0010\u0012\u001a\u0004\b\u001a\u0010\u001bR.\u0010$\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u001d0\u001c8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b \u0010!\"\u0004\b\"\u0010#¨\u0006'"}, d2 = {"Ljp/tokyodisneyresort/portalapp/ui/main/list/C;", "Landroidx/fragment/app/o;", "<init>", "()V", "", "Lta/g;", "sortTypes", "selectedSortType", "Landroid/view/View;", "X", "(Ljava/util/List;Lta/g;)Landroid/view/View;", "Landroid/os/Bundle;", "savedInstanceState", "Landroid/app/Dialog;", "C", "(Landroid/os/Bundle;)Landroid/app/Dialog;", "", "q", "Lza/k;", "c0", "()I", "topMargin", "r", "b0", "()Ljava/util/List;", "s", "a0", "()Lta/g;", "Lkotlin/Function1;", "Lza/G;", "t", "LKa/l;", "getOnSelectSortType", "()LKa/l;", "f0", "(LKa/l;)V", "onSelectSortType", "u", "a", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
public final class C extends androidx.fragment.app.o {

    /* JADX INFO: renamed from: u, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: q, reason: from kotlin metadata */
    private final p079za.k topMargin = p079za.l.a(new Ka.a() { // from class: jp.tokyodisneyresort.portalapp.ui.main.list.y
        @Override // Ka.a
        public final Object invoke() {
            return Integer.valueOf(C.h0(this.a));
        }
    });

    /* JADX INFO: renamed from: r, reason: from kotlin metadata */
    private final p079za.k sortTypes = p079za.l.a(new Ka.a() { // from class: jp.tokyodisneyresort.portalapp.ui.main.list.z
        @Override // Ka.a
        public final Object invoke() {
            return C.g0(this.a);
        }
    });

    /* JADX INFO: renamed from: s, reason: from kotlin metadata */
    private final p079za.k selectedSortType = p079za.l.a(new Ka.a() { // from class: jp.tokyodisneyresort.portalapp.ui.main.list.A
        @Override // Ka.a
        public final Object invoke() {
            return C.e0(this.a);
        }
    });

    /* JADX INFO: renamed from: t, reason: from kotlin metadata */
    private Ka.l<? super p058ta.g, G> onSelectSortType = new Ka.l() { // from class: jp.tokyodisneyresort.portalapp.ui.main.list.B
        @Override // Ka.l
        public final Object invoke(Object obj) {
            return C.d0((p058ta.g) obj);
        }
    };

    /* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.ui.main.list.C$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: SortMenuDialogFragment.kt */
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J+\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00042\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\u0006\u0010\t\u001a\u00020\u0007¢\u0006\u0004\b\u000b\u0010\fR\u0014\u0010\u000e\u001a\u00020\r8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0010\u001a\u00020\r8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0010\u0010\u000fR\u0014\u0010\u0011\u001a\u00020\r8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0011\u0010\u000fR\u0014\u0010\u0012\u001a\u00020\r8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0012\u0010\u000f¨\u0006\u0013"}, d2 = {"Ljp/tokyodisneyresort/portalapp/ui/main/list/C$a;", "", "<init>", "()V", "", "topMargin", "", "Lta/g;", "sortTypes", "selectedSortType", "Ljp/tokyodisneyresort/portalapp/ui/main/list/C;", "a", "(ILjava/util/List;Lta/g;)Ljp/tokyodisneyresort/portalapp/ui/main/list/C;", "", "TAG", "Ljava/lang/String;", "KEY_TOP_MARGIN", "KEY_SORT_TYPES", "KEY_SELECTED_SORT_TYPE", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(C1338k c1338k) {
            this();
        }

        public final C a(int topMargin, List<? extends p058ta.g> sortTypes, p058ta.g selectedSortType) {
            C1346t.f(sortTypes, "sortTypes");
            C1346t.f(selectedSortType, "selectedSortType");
            ArrayList arrayList = new ArrayList(C1321q.v(sortTypes, 10));
            Iterator<T> it = sortTypes.iterator();
            while (it.hasNext()) {
                arrayList.add(((p058ta.g) it.next()).name());
            }
            String[] strArr = (String[]) arrayList.toArray(new String[0]);
            Bundle bundle = new Bundle();
            bundle.putInt("key_top_margin", topMargin);
            bundle.putStringArray("key_sort_types", strArr);
            bundle.putString("key_selected_sort_type", selectedSortType.name());
            C c = new C();
            c.setArguments(bundle);
            return c;
        }

        private Companion() {
        }
    }

    /* JADX INFO: compiled from: LambdaListeners.kt */
    @Metadata(k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public static final class b implements View.OnClickListener {
        public b() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            C.this.w();
        }
    }

    private final View X(List<? extends p058ta.g> sortTypes, p058ta.g selectedSortType) {
        p4 p4VarD = p4.D(getLayoutInflater());
        C1346t.e(p4VarD, "inflate(...)");
        ImageButton buttonCloseSortMenu = p4VarD.w;
        C1346t.e(buttonCloseSortMenu, "buttonCloseSortMenu");
        buttonCloseSortMenu.setOnClickListener(new b());
        RadioGroup sortTypeRadioGroup = p4VarD.x;
        C1346t.e(sortTypeRadioGroup, "sortTypeRadioGroup");
        C1939o0.A(sortTypes, sortTypeRadioGroup, new Ka.l() { // from class: jp.tokyodisneyresort.portalapp.ui.main.list.w
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return C.Y(this.a, (p058ta.g) obj);
            }
        });
        p4VarD.x.check(selectedSortType.ordinal());
        p4VarD.x.setOnCheckedChangeListener(new RadioGroup.OnCheckedChangeListener() { // from class: jp.tokyodisneyresort.portalapp.ui.main.list.x
            @Override // android.widget.RadioGroup.OnCheckedChangeListener
            public final void onCheckedChanged(RadioGroup radioGroup, int i) {
                C.Z(this.a, radioGroup, i);
            }
        });
        View viewO = p4VarD.o();
        C1346t.e(viewO, "getRoot(...)");
        return viewO;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final RadioButton Y(C c, p058ta.g it) {
        C1346t.f(it, "it");
        View viewInflate = View.inflate(c.getContext(), R.layout.list_item_radio_button, null);
        C1346t.d(viewInflate, "null cannot be cast to non-null type android.widget.RadioButton");
        RadioButton radioButton = (RadioButton) viewInflate;
        radioButton.setText(it.getLabelId());
        radioButton.setId(it.ordinal());
        return radioButton;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Z(C c, RadioGroup radioGroup, int i) {
        C1346t.f(radioGroup, "<unused var>");
        c.onSelectSortType.invoke(p058ta.g.values()[i]);
    }

    private final p058ta.g a0() {
        return (p058ta.g) this.selectedSortType.getValue();
    }

    private final List<p058ta.g> b0() {
        return (List) this.sortTypes.getValue();
    }

    private final int c0() {
        return ((Number) this.topMargin.getValue()).intValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G d0(p058ta.g it) {
        C1346t.f(it, "it");
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final p058ta.g e0(C c) {
        String string;
        Bundle arguments = c.getArguments();
        if (arguments == null || (string = arguments.getString("key_selected_sort_type")) == null) {
            string = "AREA";
        }
        return p058ta.g.valueOf(string);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List g0(C c) {
        ArrayList arrayList;
        String[] stringArray;
        Bundle arguments = c.getArguments();
        if (arguments == null || (stringArray = arguments.getStringArray("key_sort_types")) == null) {
            arrayList = null;
        } else {
            arrayList = new ArrayList(stringArray.length);
            for (String str : stringArray) {
                C1346t.c(str);
                arrayList.add(p058ta.g.valueOf(str));
            }
        }
        return arrayList == null ? C1321q.k() : arrayList;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int h0(C c) {
        Bundle arguments = c.getArguments();
        if (arguments != null) {
            return arguments.getInt("key_top_margin", 0);
        }
        return 0;
    }

    public Dialog C(Bundle savedInstanceState) {
        Dialog dialog = new Dialog(requireContext());
        dialog.setContentView(X(b0(), a0()));
        Window window = dialog.getWindow();
        if (window != null) {
            window.setLayout(-1, -2);
            window.setBackgroundDrawable(new ColorDrawable(0));
            WindowManager.LayoutParams attributes = window.getAttributes();
            attributes.gravity = 48;
            attributes.y = c0();
            e0.b(window, false);
        }
        return dialog;
    }

    public final void f0(Ka.l<? super p058ta.g, G> lVar) {
        C1346t.f(lVar, "<set-?>");
        this.onSelectSortType = lVar;
    }
}
