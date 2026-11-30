package zg0;

import android.annotation.TargetApi;
import android.content.Context;
import android.content.SharedPreferences;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import xg0.v;

/* JADX INFO: loaded from: hkdl-dex\classes4.dex */
public class a {
    private final v a;
    private final View b;
    private boolean c = false;
    private final h d = new h(this);
    private final d e = new d(this);

    public a(Fragment fragment) {
        this.b = null;
        this.a = new v(fragment);
        View viewInflate = fragment.getLayoutInflater().inflate(ug0.a.b, (ViewGroup) null);
        this.b = viewInflate;
        viewInflate.setVisibility(8);
    }

    private void f() {
        View viewFindViewById = this.b.findViewById(ig0.g.f);
        if (this.a.c()) {
            this.b.setVisibility(0);
            viewFindViewById.setOnClickListener(this.d);
        } else {
            if (this.a.b().getBoolean("DeniedPermission", false)) {
                this.b.setVisibility(0);
                viewFindViewById.setOnClickListener(this.e);
                return;
            }
            this.b.setVisibility(8);
            if (this.c) {
                return;
            }
            this.a.e(new String[]{"android.permission.CAMERA"});
            this.c = true;
        }
    }

    static void g(a aVar) {
        if (aVar.c) {
            return;
        }
        aVar.a.e(new String[]{"android.permission.CAMERA"});
        aVar.c = true;
    }

    static boolean h(a aVar, Context context) {
        aVar.getClass();
        return context.getApplicationContext().getPackageManager().isInstantApp();
    }

    public void c() {
        if (!e()) {
            f();
            return;
        }
        View view = this.b;
        if (view != null) {
            view.setVisibility(8);
        }
    }

    public View d() {
        return this.b;
    }

    public boolean e() {
        return this.a.d() == 0;
    }

    @TargetApi(23)
    public void i(int i, String[] strArr, int[] iArr) {
        this.c = false;
        if (i != 69) {
            return;
        }
        for (int i2 = 0; i2 < strArr.length; i2++) {
            if (strArr[i2].equals("android.permission.CAMERA")) {
                if (iArr[i2] != 0) {
                    break;
                }
                SharedPreferences.Editor editorEdit = this.a.b().edit();
                editorEdit.putBoolean("DeniedPermission", false);
                editorEdit.apply();
                this.b.setVisibility(8);
                return;
            }
        }
        SharedPreferences.Editor editorEdit2 = this.a.b().edit();
        editorEdit2.putBoolean("DeniedPermission", true);
        editorEdit2.apply();
        this.b.setVisibility(0);
        View viewFindViewById = this.b.findViewById(ig0.g.f);
        if (this.a.c()) {
            viewFindViewById.setOnClickListener(this.d);
        } else {
            viewFindViewById.setOnClickListener(this.e);
        }
    }

    public void j() {
        if (e()) {
            SharedPreferences.Editor editorEdit = this.a.b().edit();
            editorEdit.putBoolean("DeniedPermission", false);
            editorEdit.apply();
        }
    }
}
