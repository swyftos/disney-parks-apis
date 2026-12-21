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

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes2.dex */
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

    public final void onCreateMenu(Menu menu, MenuInflater menuInflater) {
        CharSequence title;
        Intrinsics.checkNotNullParameter(menu, "menu");
        Intrinsics.checkNotNullParameter(menuInflater, "menuInflater");
        menu.clear();
        menuInflater.inflate(this.a, menu);
        MenuItem menuItemFindItem = menu.findItem(R.id.ujet_menu_item_exit);
        if (menuItemFindItem != null) {
            Activity activity = this.d;
            Intrinsics.checkNotNullParameter(activity, "context");
            Intrinsics.checkNotNullParameter(menuItemFindItem, "menuItem");
            Intrinsics.checkNotNullParameter(activity, "context");
            Typeface typeFace = UjetStyle.INSTANCE.getInstance(activity, (Configuration) EntryPointFactory.INSTANCE.provideEntryPoint(Configuration.class)).getTypeFace();
            if (typeFace != null && (title = menuItemFindItem.getTitle()) != null && title.length() != 0) {
                SpannableString spannableString = new SpannableString(menuItemFindItem.getTitle());
                spannableString.setSpan(new StyleUtil.CustomTypefaceSpan(typeFace), 0, spannableString.length(), 0);
                menuItemFindItem.setTitle(spannableString);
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

    public /* bridge */ /* synthetic */ void onMenuClosed(Menu menu) {
        super.onMenuClosed(menu);
    }

    public final boolean onMenuItemSelected(MenuItem menuItem) {
        Intrinsics.checkNotNullParameter(menuItem, "menuItem");
        return ((Boolean) this.e.invoke(Integer.valueOf(menuItem.getItemId()))).booleanValue();
    }

    public /* bridge */ /* synthetic */ void onPrepareMenu(Menu menu) {
        super.onPrepareMenu(menu);
    }
}
