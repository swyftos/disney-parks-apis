package co.ujet.android.extensions;

import android.app.Activity;
import android.graphics.Typeface;
import android.text.SpannableString;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import androidx.core.view.MenuProvider;
import androidx.fragment.app.FragmentActivity;
import co.ujet.android.R;
import co.ujet.android.modulemanager.EntryPointFactory;
import co.ujet.android.modulemanager.entrypoints.configuration.Configuration;
import co.ujet.android.ui.style.UjetStyle;
import co.ujet.android.ui.util.StyleUtil;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\b\n\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"co/ujet/android/extensions/FragmentExtensionsKt$registerNavigationBarMenu$menuProvider$1", "Landroidx/core/view/MenuProvider;", "ujet_basicRelease"}, k = 1, mv = {1, 8, 0})
@SourceDebugExtension({"SMAP\nFragmentExtensions.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FragmentExtensions.kt\nco/ujet/android/extensions/FragmentExtensionsKt$registerNavigationBarMenu$menuProvider$1\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 Menu.kt\nandroidx/core/view/MenuKt\n*L\n1#1,85:1\n1#2:86\n46#3:87\n29#3:88\n*S KotlinDebug\n*F\n+ 1 FragmentExtensions.kt\nco/ujet/android/extensions/FragmentExtensionsKt$registerNavigationBarMenu$menuProvider$1\n*L\n58#1:87\n60#1:88\n*E\n"})
public final class FragmentExtensionsKt$registerNavigationBarMenu$menuProvider$1 implements MenuProvider {
    public final /* synthetic */ int a;
    public final /* synthetic */ Function1 b;
    public final /* synthetic */ Function1 c;
    public final /* synthetic */ Activity d;
    public final /* synthetic */ Function1 e;

    public FragmentExtensionsKt$registerNavigationBarMenu$menuProvider$1(int i, Function1 function1, Function1 function2, FragmentActivity fragmentActivity, Function1 function3) {
        this.a = i;
        this.b = function1;
        this.c = function2;
        this.d = fragmentActivity;
        this.e = function3;
    }

    @Override // androidx.core.view.MenuProvider
    public final void onCreateMenu(Menu menu, MenuInflater menuInflater) {
        CharSequence title;
        Intrinsics.checkNotNullParameter(menu, "menu");
        Intrinsics.checkNotNullParameter(menuInflater, "menuInflater");
        menu.clear();
        menuInflater.inflate(this.a, menu);
        MenuItem menuItem = menu.findItem(R.id.ujet_menu_item_exit);
        if (menuItem != null) {
            Activity context = this.d;
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(menuItem, "menuItem");
            Intrinsics.checkNotNullParameter(context, "context");
            Typeface typeFace = UjetStyle.INSTANCE.getInstance(context, (Configuration) EntryPointFactory.INSTANCE.provideEntryPoint(Configuration.class)).getTypeFace();
            if (typeFace != null && (title = menuItem.getTitle()) != null && title.length() != 0) {
                SpannableString spannableString = new SpannableString(menuItem.getTitle());
                spannableString.setSpan(new StyleUtil.CustomTypefaceSpan(typeFace), 0, spannableString.length(), 0);
                menuItem.setTitle(spannableString);
            }
        }
        Function1 function1 = this.b;
        if (function1 != null) {
        }
        if (menu.size() >= 1) {
            MenuItem item = menu.getItem(0);
            Function1 function2 = this.c;
            if (function2 != null) {
            }
        }
    }

    @Override // androidx.core.view.MenuProvider
    public /* bridge */ /* synthetic */ void onMenuClosed(Menu menu) {
        super.onMenuClosed(menu);
    }

    @Override // androidx.core.view.MenuProvider
    public final boolean onMenuItemSelected(MenuItem menuItem) {
        Intrinsics.checkNotNullParameter(menuItem, "menuItem");
        return ((Boolean) this.e.invoke(Integer.valueOf(menuItem.getItemId()))).booleanValue();
    }

    @Override // androidx.core.view.MenuProvider
    public /* bridge */ /* synthetic */ void onPrepareMenu(Menu menu) {
        super.onPrepareMenu(menu);
    }
}
