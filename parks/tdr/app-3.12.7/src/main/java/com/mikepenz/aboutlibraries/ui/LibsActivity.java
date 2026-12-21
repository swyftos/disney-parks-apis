package com.mikepenz.aboutlibraries.ui;

import Q6.f;
import android.os.Bundle;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.widget.EditText;
import androidx.appcompat.app.a;
import androidx.appcompat.app.c;
import androidx.appcompat.widget.SearchView;
import androidx.appcompat.widget.Toolbar;
import androidx.fragment.app.Q;
import com.mikepenz.aboutlibraries.R$id;
import com.mikepenz.aboutlibraries.R$layout;
import com.mikepenz.aboutlibraries.R$menu;
import p144kotlin.Metadata;
import p144kotlin.jvm.internal.C4448t;
import p337za.G;

/* JADX INFO: compiled from: LibsActivity.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0016\u0018\u00002\u00020\u00012\u00020\u0002B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0019\u0010\b\u001a\u00020\u00072\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005H\u0016¢\u0006\u0004\b\b\u0010\tJ\u0019\u0010\r\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0011\u001a\u00020\f2\u0006\u0010\u0010\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u0019\u0010\u0015\u001a\u00020\f2\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013H\u0016¢\u0006\u0004\b\u0015\u0010\u0016J\u0019\u0010\u0018\u001a\u00020\f2\b\u0010\u0017\u001a\u0004\u0018\u00010\u0013H\u0016¢\u0006\u0004\b\u0018\u0010\u0016R\u0016\u0010\u001c\u001a\u00020\u00198\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u001a\u0010\u001b¨\u0006\u001d"}, d2 = {"Lcom/mikepenz/aboutlibraries/ui/LibsActivity;", "Landroidx/appcompat/app/c;", "Landroidx/appcompat/widget/SearchView$m;", "<init>", "()V", "Landroid/os/Bundle;", "savedInstanceState", "Lza/G;", "onCreate", "(Landroid/os/Bundle;)V", "Landroid/view/Menu;", "menu", "", "onCreateOptionsMenu", "(Landroid/view/Menu;)Z", "Landroid/view/MenuItem;", "item", "onOptionsItemSelected", "(Landroid/view/MenuItem;)Z", "", "query", "F", "(Ljava/lang/String;)Z", "newText", "w", "Lcom/mikepenz/aboutlibraries/ui/LibsSupportFragment;", "c", "Lcom/mikepenz/aboutlibraries/ui/LibsSupportFragment;", "fragment", "aboutlibraries"}, k = 1, mv = {1, 5, 1}, xi = 48)
public class LibsActivity extends c implements SearchView.m {

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private LibsSupportFragment fragment;

    @Override // androidx.appcompat.widget.SearchView.m
    public boolean F(String query) {
        LibsSupportFragment libsSupportFragment = this.fragment;
        if (libsSupportFragment == null) {
            C4448t.w("fragment");
            libsSupportFragment = null;
        }
        libsSupportFragment.getFilter().filter(query);
        return true;
    }

    @Override // androidx.fragment.app.ActivityC2321u, androidx.view.ComponentActivity, androidx.core.app.e, android.app.Activity
    public void onCreate(Bundle savedInstanceState) {
        Bundle extras = getIntent().getExtras();
        LibsSupportFragment libsSupportFragment = null;
        if (extras != null && extras.getBoolean("ABOUT_LIBRARIES_EDGE_TO_EDGE")) {
            f.e(this, null, 1, null);
        }
        super.onCreate(savedInstanceState);
        setContentView(R$layout.activity_opensource);
        String string = "";
        if (extras != null) {
            string = extras.getString("ABOUT_LIBRARIES_TITLE", "");
            C4448t.e(string, "bundle.getString(Libs.BUNDLE_TITLE, \"\")");
        }
        LibsSupportFragment libsSupportFragment2 = new LibsSupportFragment();
        libsSupportFragment2.setArguments(extras);
        G g10 = G.f62060a;
        this.fragment = libsSupportFragment2;
        Toolbar toolbar = (Toolbar) findViewById(R$id.toolbar);
        p1(toolbar);
        a aVarF1 = f1();
        if (aVarF1 != null) {
            aVarF1.s(true);
            aVarF1.t(string.length() > 0);
            aVarF1.v(string);
        }
        C4448t.e(toolbar, "toolbar");
        f.h(toolbar, 48, 8388611, 8388613);
        Q qR = getSupportFragmentManager().r();
        int i10 = R$id.frame_container;
        LibsSupportFragment libsSupportFragment3 = this.fragment;
        if (libsSupportFragment3 == null) {
            C4448t.w("fragment");
        } else {
            libsSupportFragment = libsSupportFragment3;
        }
        qR.p(i10, libsSupportFragment).i();
    }

    @Override // android.app.Activity
    public boolean onCreateOptionsMenu(Menu menu) {
        boolean booleanExtra = getIntent().getBooleanExtra("ABOUT_LIBRARIES_SEARCH_ENABLED", false);
        if (menu != null && booleanExtra) {
            getMenuInflater().inflate(R$menu.menu_aboutlibs, menu);
            View actionView = menu.findItem(R$id.action_menu_search).getActionView();
            SearchView searchView = actionView instanceof SearchView ? (SearchView) actionView : null;
            EditText editText = searchView != null ? (EditText) searchView.findViewById(androidx.appcompat.R$id.search_src_text) : null;
            if (editText != null) {
                editText.setTextColor(-1);
            }
            if (editText != null) {
                editText.setHintTextColor(-1);
            }
            if (searchView != null) {
                searchView.setMaxWidth(Integer.MAX_VALUE);
            }
            if (searchView != null) {
                searchView.setOnQueryTextListener(this);
            }
        }
        return super.onCreateOptionsMenu(menu);
    }

    @Override // android.app.Activity
    public boolean onOptionsItemSelected(MenuItem item) {
        C4448t.f(item, "item");
        if (item.getItemId() != 16908332) {
            return false;
        }
        finish();
        return true;
    }

    @Override // androidx.appcompat.widget.SearchView.m
    public boolean w(String newText) {
        LibsSupportFragment libsSupportFragment = this.fragment;
        if (libsSupportFragment == null) {
            C4448t.w("fragment");
            libsSupportFragment = null;
        }
        libsSupportFragment.getFilter().filter(newText);
        return true;
    }
}
