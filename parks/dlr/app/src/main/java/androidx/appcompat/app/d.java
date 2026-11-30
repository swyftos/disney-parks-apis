package androidx.appcompat.app;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.widget.Toolbar;
import androidx.appcompat.widget.n0;
import androidx.core.app.ActivityCompat;
import androidx.core.app.NavUtils;
import androidx.core.app.TaskStackBuilder;

/* JADX INFO: loaded from: dlr-dex\classes.dex */
public class d extends androidx.fragment.app.r implements e, TaskStackBuilder.SupportParentable {
    private static final String DELEGATE_TAG = "androidx:appcompat";
    private g mDelegate;
    private Resources mResources;

    class a implements n9.g.b {
        a() {
        }

        public Bundle saveState() {
            Bundle bundle = new Bundle();
            d.this.getDelegate().G(bundle);
            return bundle;
        }
    }

    class b implements f.b {
        b() {
        }

        @Override // f.b
        public void a(Context context) {
            g delegate = d.this.getDelegate();
            delegate.y();
            delegate.C(d.this.getSavedStateRegistry().a(d.DELEGATE_TAG));
        }
    }

    public d() {
        initDelegate();
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void initDelegate() {
        getSavedStateRegistry().c(DELEGATE_TAG, new a());
        addOnContextAvailableListener(new b());
    }

    private boolean performMenuItemShortcut(KeyEvent keyEvent) {
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void addContentView(View view, ViewGroup.LayoutParams layoutParams) {
        initializeViewTreeOwners();
        getDelegate().f(view, layoutParams);
    }

    /* JADX WARN: Multi-variable type inference failed */
    protected void attachBaseContext(Context context) {
        super/*android.content.ContextWrapper*/.attachBaseContext(getDelegate().j(context));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void closeOptionsMenu() {
        androidx.appcompat.app.a supportActionBar = getSupportActionBar();
        if (getWindow().hasFeature(0)) {
            if (supportActionBar == null || !supportActionBar.f()) {
                super/*android.app.Activity*/.closeOptionsMenu();
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public boolean dispatchKeyEvent(KeyEvent keyEvent) {
        int keyCode = keyEvent.getKeyCode();
        androidx.appcompat.app.a supportActionBar = getSupportActionBar();
        if (keyCode == 82 && supportActionBar != null && supportActionBar.p(keyEvent)) {
            return true;
        }
        return super/*androidx.core.app.ComponentActivity*/.dispatchKeyEvent(keyEvent);
    }

    public <T extends View> T findViewById(int i6) {
        return (T) getDelegate().n(i6);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public g getDelegate() {
        if (this.mDelegate == null) {
            this.mDelegate = g.k(this, this);
        }
        return this.mDelegate;
    }

    public androidx.appcompat.app.b getDrawerToggleDelegate() {
        return getDelegate().s();
    }

    public MenuInflater getMenuInflater() {
        return getDelegate().v();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public Resources getResources() {
        if (this.mResources == null && n0.c()) {
            this.mResources = new n0(this, super/*android.content.Context*/.getResources());
        }
        Resources resources = this.mResources;
        return resources == null ? super/*android.content.Context*/.getResources() : resources;
    }

    public androidx.appcompat.app.a getSupportActionBar() {
        return getDelegate().x();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // androidx.core.app.TaskStackBuilder.SupportParentable
    public Intent getSupportParentActivityIntent() {
        return NavUtils.getParentActivityIntent(this);
    }

    public void invalidateOptionsMenu() {
        getDelegate().z();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void onConfigurationChanged(Configuration configuration) {
        super/*androidx.activity.s*/.onConfigurationChanged(configuration);
        getDelegate().B(configuration);
        if (this.mResources != null) {
            this.mResources.updateConfiguration(super/*android.content.Context*/.getResources().getConfiguration(), super/*android.content.Context*/.getResources().getDisplayMetrics());
        }
    }

    public void onContentChanged() {
        onSupportContentChanged();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void onCreateSupportNavigateUpTaskStack(TaskStackBuilder taskStackBuilder) {
        taskStackBuilder.addParentStack((Activity) this);
    }

    protected void onDestroy() {
        super.onDestroy();
        getDelegate().D();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public boolean onKeyDown(int i6, KeyEvent keyEvent) {
        if (performMenuItemShortcut(keyEvent)) {
            return true;
        }
        return super/*android.app.Activity*/.onKeyDown(i6, keyEvent);
    }

    protected void onLocalesChanged(t4.j jVar) {
    }

    public final boolean onMenuItemSelected(int i6, MenuItem menuItem) {
        if (super.onMenuItemSelected(i6, menuItem)) {
            return true;
        }
        androidx.appcompat.app.a supportActionBar = getSupportActionBar();
        if (menuItem.getItemId() != 16908332 || supportActionBar == null || (supportActionBar.i() & 4) == 0) {
            return false;
        }
        return onSupportNavigateUp();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public boolean onMenuOpened(int i6, Menu menu) {
        return super/*android.app.Activity*/.onMenuOpened(i6, menu);
    }

    protected void onNightModeChanged(int i6) {
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void onPanelClosed(int i6, Menu menu) {
        super/*androidx.activity.s*/.onPanelClosed(i6, menu);
    }

    /* JADX WARN: Multi-variable type inference failed */
    protected void onPostCreate(Bundle bundle) {
        super/*android.app.Activity*/.onPostCreate(bundle);
        getDelegate().E(bundle);
    }

    protected void onPostResume() {
        super.onPostResume();
        getDelegate().F();
    }

    public void onPrepareSupportNavigateUpTaskStack(TaskStackBuilder taskStackBuilder) {
    }

    protected void onStart() {
        super.onStart();
        getDelegate().H();
    }

    protected void onStop() {
        super.onStop();
        getDelegate().I();
    }

    @Override // androidx.appcompat.app.e
    public void onSupportActionModeFinished(androidx.appcompat.view.b bVar) {
    }

    @Override // androidx.appcompat.app.e
    public void onSupportActionModeStarted(androidx.appcompat.view.b bVar) {
    }

    @Deprecated
    public void onSupportContentChanged() {
    }

    /* JADX WARN: Multi-variable type inference failed */
    public boolean onSupportNavigateUp() {
        Intent supportParentActivityIntent = getSupportParentActivityIntent();
        if (supportParentActivityIntent == null) {
            return false;
        }
        if (!supportShouldUpRecreateTask(supportParentActivityIntent)) {
            supportNavigateUpTo(supportParentActivityIntent);
            return true;
        }
        TaskStackBuilder taskStackBuilderCreate = TaskStackBuilder.create(this);
        onCreateSupportNavigateUpTaskStack(taskStackBuilderCreate);
        onPrepareSupportNavigateUpTaskStack(taskStackBuilderCreate);
        taskStackBuilderCreate.startActivities();
        try {
            ActivityCompat.finishAffinity(this);
            return true;
        } catch (IllegalStateException unused) {
            finish();
            return true;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    protected void onTitleChanged(CharSequence charSequence, int i6) {
        super/*android.app.Activity*/.onTitleChanged(charSequence, i6);
        getDelegate().U(charSequence);
    }

    @Override // androidx.appcompat.app.e
    public androidx.appcompat.view.b onWindowStartingSupportActionMode(androidx.appcompat.view.b.a aVar) {
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void openOptionsMenu() {
        androidx.appcompat.app.a supportActionBar = getSupportActionBar();
        if (getWindow().hasFeature(0)) {
            if (supportActionBar == null || !supportActionBar.q()) {
                super/*android.app.Activity*/.openOptionsMenu();
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void setContentView(int i6) {
        initializeViewTreeOwners();
        getDelegate().M(i6);
    }

    public void setSupportActionBar(Toolbar toolbar) {
        getDelegate().S(toolbar);
    }

    @Deprecated
    public void setSupportProgress(int i6) {
    }

    @Deprecated
    public void setSupportProgressBarIndeterminate(boolean z5) {
    }

    @Deprecated
    public void setSupportProgressBarIndeterminateVisibility(boolean z5) {
    }

    @Deprecated
    public void setSupportProgressBarVisibility(boolean z5) {
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void setTheme(int i6) {
        super/*android.content.Context*/.setTheme(i6);
        getDelegate().T(i6);
    }

    public androidx.appcompat.view.b startSupportActionMode(androidx.appcompat.view.b.a aVar) {
        return getDelegate().V(aVar);
    }

    public void supportInvalidateOptionsMenu() {
        getDelegate().z();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void supportNavigateUpTo(Intent intent) {
        NavUtils.navigateUpTo(this, intent);
    }

    public boolean supportRequestWindowFeature(int i6) {
        return getDelegate().L(i6);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public boolean supportShouldUpRecreateTask(Intent intent) {
        return NavUtils.shouldUpRecreateTask(this, intent);
    }

    public d(int i6) {
        super(i6);
        initDelegate();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void setContentView(View view) {
        initializeViewTreeOwners();
        getDelegate().N(view);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void setContentView(View view, ViewGroup.LayoutParams layoutParams) {
        initializeViewTreeOwners();
        getDelegate().O(view, layoutParams);
    }
}
