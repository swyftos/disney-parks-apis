package ak;

import android.view.View;
import android.widget.AdapterView;
import androidx.appcompat.widget.AppCompatEditText;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes13.dex */
public final class cf implements AdapterView.OnItemSelectedListener {
    public final /* synthetic */ ab a;
    public final /* synthetic */ List<String> b;
    public final /* synthetic */ View c;

    public cf(ab abVar, List<String> list, View view) {
        this.a = abVar;
        this.b = list;
        this.c = view;
    }

    @Override // android.widget.AdapterView.OnItemSelectedListener
    public final void onItemSelected(@Nullable AdapterView<?> adapterView, @Nullable View view, int i, long j) {
        o4 o4Var = this.a.a;
        o4 o4Var2 = null;
        if (o4Var == null) {
            Intrinsics.throwUninitializedPropertyAccessException("settingsViewModel");
            o4Var = null;
        }
        String str = this.b.get(i);
        Intrinsics.checkNotNullExpressionValue(str, "presets[position]");
        String str2 = str;
        o4Var.getClass();
        Intrinsics.checkNotNullParameter(str2, "value");
        dj.d dVar = o4Var.b;
        dj.c cVar = dj.c.DEVELOPER_SESSION_REPLAY_PRESET_URL;
        dVar.l(cVar, str2);
        boolean z = i == 1;
        ab abVar = this.a;
        View view2 = this.c;
        String str3 = this.b.get(i);
        Intrinsics.checkNotNullExpressionValue(str3, "presets[position]");
        String str4 = str3;
        abVar.getClass();
        AppCompatEditText appCompatEditTextFindViewById = view2.findViewById(uh.n.contentsquare_session_replay_url_preference);
        appCompatEditTextFindViewById.setEnabled(z);
        if (!z) {
            appCompatEditTextFindViewById.setText(str4);
            o4 o4Var3 = abVar.a;
            if (o4Var3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("settingsViewModel");
            } else {
                o4Var2 = o4Var3;
            }
            o4Var2.getClass();
            Intrinsics.checkNotNullParameter(str4, "value");
            o4Var2.b.l(dj.c.DEVELOPER_SESSION_REPLAY_URL, str4);
            return;
        }
        o4 o4Var4 = abVar.a;
        if (o4Var4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("settingsViewModel");
        } else {
            o4Var2 = o4Var4;
        }
        dj.d dVar2 = o4Var2.b;
        dj.c cVar2 = dj.c.DEVELOPER_SESSION_REPLAY_URL;
        String strF = dVar2.f(cVar, "from_configuration");
        Intrinsics.checkNotNull(strF);
        String strF2 = dVar2.f(cVar2, strF);
        Intrinsics.checkNotNull(strF2);
        appCompatEditTextFindViewById.setText(strF2);
        Intrinsics.checkNotNullExpressionValue(appCompatEditTextFindViewById, "setupSessionReplayUrl$lambda$11");
        appCompatEditTextFindViewById.addTextChangedListener(new qg(abVar));
    }

    @Override // android.widget.AdapterView.OnItemSelectedListener
    public final void onNothingSelected(@Nullable AdapterView<?> adapterView) {
    }
}
