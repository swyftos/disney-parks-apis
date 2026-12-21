package co.ujet.android.clean.presentation.language;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.activity.OnBackPressedDispatcher;
import androidx.fragment.app.FragmentActivity;
import co.ujet.android.R;
import co.ujet.android.app.FragmentHelper;
import co.ujet.android.app.common.BaseFragment;
import co.ujet.android.clean.domain.UseCase;
import co.ujet.android.clean.domain.UseCaseHandler;
import co.ujet.android.clean.domain.enduser.usecase.SaveUserPreferredLanguage;
import co.ujet.android.clean.domain.language.usecase.ChooseLanguage;
import co.ujet.android.clean.domain.language.usecase.GetAvailableLanguages;
import co.ujet.android.clean.presentation.UjetBaseActivity;
import co.ujet.android.clean.presentation.entry.EntryFragment;
import co.ujet.android.common.util.LocaleUtil;
import co.ujet.android.commons.util.AccessibilityUtil;
import co.ujet.android.data.LocalRepository;
import co.ujet.android.internal.Configuration;
import co.ujet.android.internal.Injection;
import co.ujet.android.libs.materialcamera.util.Degrees;
import co.ujet.android.ui.button.FancyButton;
import co.ujet.android.ui.picker.Picker;
import co.ujet.android.ui.picker.PickerSettings;
import co.ujet.android.ui.style.UjetStyle;
import co.ujet.android.ui.style.UjetViewStyler;
import java.text.Collator;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes2.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u00012\u00020\u0002:\u0001\u0005B\u0007¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0006"}, d2 = {"Lco/ujet/android/clean/presentation/language/LanguageFragment;", "Lco/ujet/android/app/common/BaseFragment;", "Lco/ujet/android/clean/presentation/language/LanguageContract$View;", "<init>", "()V", "Companion", "ujet_basicRelease"}, k = 1, mv = {1, 8, 0})
@SourceDebugExtension({"SMAP\nLanguageFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LanguageFragment.kt\nco/ujet/android/clean/presentation/language/LanguageFragment\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n*L\n1#1,215:1\n1863#2,2:216\n13411#3,3:218\n*S KotlinDebug\n*F\n+ 1 LanguageFragment.kt\nco/ujet/android/clean/presentation/language/LanguageFragment\n*L\n170#1:216,2\n179#1:218,3\n*E\n"})
public final class LanguageFragment extends BaseFragment implements LanguageContract.View {
    public Picker e;
    public FancyButton f;
    public String g;
    public LanguagePresenter h;
    public final ArrayList i = new ArrayList();
    public final ArrayList j = new ArrayList();
    public final LinkedHashMap k = new LinkedHashMap();

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0003\u0010\u0004R\u0014\u0010\u0005\u001a\u00020\u00028\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0005\u0010\u0004¨\u0006\u0006"}, d2 = {"Lco/ujet/android/clean/presentation/language/LanguageFragment$Companion;", "", "", "SELECTED_LANGUAGE_INDEX_KEY", "Ljava/lang/String;", "TAG", "ujet_basicRelease"}, k = 1, mv = {1, 8, 0})
    public static final class Companion {
    }

    public static final void a(final LanguageFragment languageFragment) {
        Intrinsics.checkNotNullParameter(languageFragment, "this$0");
        AccessibilityUtil.setupKeyboardAccessibility$default(AccessibilityUtil.INSTANCE, languageFragment.a, null, null, new Function1<View, Boolean>() { // from class: co.ujet.android.clean.presentation.language.LanguageFragment$handleKeyboardAccessibility$1$1
            {
                super(1);
            }

            public final Object invoke(Object obj) {
                Intrinsics.checkNotNullParameter((View) obj, "it");
                Picker picker = this.a.e;
                if (picker != null) {
                    picker.requestFocus();
                }
                return Boolean.TRUE;
            }
        }, null, new Function1<View, Boolean>() { // from class: co.ujet.android.clean.presentation.language.LanguageFragment$handleKeyboardAccessibility$1$2
            {
                super(1);
            }

            public final Object invoke(Object obj) {
                OnBackPressedDispatcher onBackPressedDispatcher;
                Intrinsics.checkNotNullParameter((View) obj, "it");
                AccessibilityUtil.INSTANCE.setBackButtonClicked(true);
                FragmentActivity activity = this.a.getActivity();
                if (activity != null && (onBackPressedDispatcher = activity.getOnBackPressedDispatcher()) != null) {
                    onBackPressedDispatcher.onBackPressed();
                }
                return Boolean.TRUE;
            }
        }, null, null, 214, null);
    }

    @Override // co.ujet.android.clean.presentation.language.LanguageContract.View
    public final void B() {
        FragmentActivity activity = getActivity();
        if (activity == null) {
            return;
        }
        Intent intent = activity.getIntent();
        activity.finish();
        startActivity(intent);
        FragmentHelper.b(this, new EntryFragment(), "EntryFragment");
    }

    public final void c(List list) {
        this.j.clear();
        this.i.clear();
        this.i.addAll(list);
        String[] stringArray = getResources().getStringArray(R.array.ujet_language_codes);
        Intrinsics.checkNotNullExpressionValue(stringArray, "resources.getStringArray…rray.ujet_language_codes)");
        String[] stringArray2 = getResources().getStringArray(R.array.ujet_language_names);
        Intrinsics.checkNotNullExpressionValue(stringArray2, "resources.getStringArray…rray.ujet_language_names)");
        this.k.clear();
        int length = stringArray.length;
        int i = 0;
        int i2 = 0;
        while (i < length) {
            String str = stringArray[i];
            int i3 = i2 + 1;
            LinkedHashMap linkedHashMap = this.k;
            Intrinsics.checkNotNullExpressionValue(str, "languageCode");
            String str2 = (String) ArraysKt.getOrNull(stringArray2, i2);
            if (str2 == null) {
                str2 = str;
            }
            Intrinsics.checkNotNullExpressionValue(str2, "supportedLanguageNames.g…ll(index) ?: languageCode");
            linkedHashMap.put(str, str2);
            i++;
            i2 = i3;
        }
        FragmentActivity activity = getActivity();
        if (activity == null) {
            return;
        }
        Locale localeA = LocaleUtil.a(activity);
        Intrinsics.checkNotNullExpressionValue(localeA, "getCurrentLocale(activity ?: return)");
        final Collator collator = Collator.getInstance(localeA);
        ArrayList arrayList = this.i;
        final Function2<String, String, Integer> function2 = new Function2<String, String, Integer>() { // from class: co.ujet.android.clean.presentation.language.LanguageFragment$setupSortedLanguages$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(2);
            }

            public final Object invoke(Object obj, Object obj2) {
                String str3 = (String) obj;
                String str4 = (String) obj2;
                Intrinsics.checkNotNullParameter(str3, "o1");
                Intrinsics.checkNotNullParameter(str4, "o2");
                return Integer.valueOf(collator.compare((String) this.a.k.get(str3), (String) this.a.k.get(str4)));
            }
        };
        CollectionsKt.sortWith(arrayList, new Comparator() { // from class: co.ujet.android.clean.presentation.language.LanguageFragment$$ExternalSyntheticLambda0
            @Override // java.util.Comparator
            public final int compare(Object obj, Object obj2) {
                return LanguageFragment.a(function2, obj, obj2);
            }
        });
        for (String str3 : this.i) {
            ArrayList arrayList2 = this.j;
            String str4 = (String) this.k.get(str3);
            if (str4 != null) {
                arrayList2.add(str4);
            }
        }
    }

    @Override // co.ujet.android.clean.presentation.language.LanguageContract.View
    public final void d(String str) {
        Intrinsics.checkNotNullParameter(str, "languageCode");
        UjetBaseActivity activity = getActivity();
        if (activity != null && (activity instanceof UjetBaseActivity)) {
            activity.t(str);
        }
    }

    @Override // co.ujet.android.app.common.BaseFragment
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        Context context = getContext();
        if (context == null) {
            return;
        }
        this.g = bundle != null ? bundle.getString("SELECTED_LANGUAGE_INDEX_KEY", null) : null;
        Intrinsics.checkNotNullParameter(context, "context");
        LocalRepository localRepository = LocalRepository.getInstance(context, Configuration.Companion.a());
        Intrinsics.checkNotNullExpressionValue(localRepository, "getInstance(context, provideConfiguration())");
        UseCaseHandler useCaseHandlerD = Injection.d();
        Intrinsics.checkNotNullParameter(context, "context");
        GetAvailableLanguages getAvailableLanguages = new GetAvailableLanguages(Injection.d(context), Injection.f(context));
        Intrinsics.checkNotNullParameter(context, "context");
        ChooseLanguage chooseLanguage = new ChooseLanguage(Injection.i(context));
        Intrinsics.checkNotNullParameter(context, "context");
        this.h = new LanguagePresenter(localRepository, useCaseHandlerD, getAvailableLanguages, chooseLanguage, new SaveUserPreferredLanguage(Injection.g(context)), this, this.g);
    }

    public final View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(layoutInflater, "inflater");
        View viewInflate = layoutInflater.inflate(R.layout.ujet_fragment_single_choice, viewGroup, false);
        UjetStyle ujetStyleP0 = p0();
        Intrinsics.checkNotNullExpressionValue(viewInflate, "view");
        UjetViewStyler.styleFragmentBackground(ujetStyleP0, viewInflate);
        Picker picker = (Picker) viewInflate.findViewById(R.id.picker);
        picker.setOnClickItemPickerListener(new Picker.PickerItemClickListener() { // from class: co.ujet.android.clean.presentation.language.LanguageFragment$onCreateView$1$1
            @Override // co.ujet.android.ui.picker.Picker.PickerItemClickListener
            public final String getLanguageCode(String str) {
                Object next;
                Iterator it = this.a.k.entrySet().iterator();
                do {
                    if (!it.hasNext()) {
                        next = null;
                        break;
                    }
                    next = it.next();
                } while (!Intrinsics.areEqual(((Map.Entry) next).getValue(), str));
                Map.Entry entry = (Map.Entry) next;
                if (entry != null) {
                    return (String) entry.getKey();
                }
                return null;
            }

            @Override // co.ujet.android.ui.picker.Picker.PickerItemClickListener
            public final void onCenterItemChanged(int i) {
                if (i < this.a.i.size()) {
                    LanguageFragment languageFragment = this.a;
                    languageFragment.g = (String) languageFragment.i.get(i);
                    LanguageFragment languageFragment2 = this.a;
                    LanguagePresenter languagePresenter = languageFragment2.h;
                    if (languagePresenter != null) {
                        String str = (String) languageFragment2.i.get(i);
                        Intrinsics.checkNotNullParameter(str, "languageCode");
                        languagePresenter.b = str;
                    }
                }
            }

            @Override // co.ujet.android.ui.picker.Picker.PickerItemClickListener
            public final void onItemClickPicker(int i, int i2, String str) {
                Intrinsics.checkNotNullParameter(str, "valueResult");
                LanguageFragment languageFragment = this.a;
                languageFragment.g = (String) CollectionsKt.getOrNull(languageFragment.i, i2);
                LanguageFragment languageFragment2 = this.a;
                LanguagePresenter languagePresenter = languageFragment2.h;
                if (languagePresenter != null) {
                    String str2 = (String) CollectionsKt.getOrNull(languageFragment2.i, i2);
                    Intrinsics.checkNotNullParameter(str2, "languageCode");
                    languagePresenter.b = str2;
                }
                FancyButton fancyButton = this.a.f;
                if (fancyButton != null) {
                    fancyButton.requestFocus();
                }
            }
        });
        this.e = picker;
        TextView textView = (TextView) viewInflate.findViewById(R.id.title_view);
        UjetStyle ujetStyleP1 = p0();
        Intrinsics.checkNotNullExpressionValue(textView, "titleTextView");
        UjetViewStyler.overrideTypeface(ujetStyleP1, textView);
        UjetViewStyler.stylePrimaryText(p0(), textView);
        textView.setText(getString(R.string.ujet_language_title));
        TextView textView2 = (TextView) viewInflate.findViewById(R.id.description);
        UjetStyle ujetStyleP2 = p0();
        Intrinsics.checkNotNullExpressionValue(textView2, "this");
        UjetViewStyler.overrideTypeface(ujetStyleP2, textView2);
        UjetViewStyler.styleSecondaryText(p0(), textView2);
        textView2.setText(R.string.ujet_language_description);
        FancyButton fancyButton = (FancyButton) viewInflate.findViewById(R.id.next_button);
        if (fancyButton != null) {
            UjetViewStyler.stylePrimaryButton(p0(), fancyButton);
            fancyButton.setOnClickListener(new View.OnClickListener() { // from class: co.ujet.android.clean.presentation.language.LanguageFragment$$ExternalSyntheticLambda2
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    LanguageFragment.a(this.f$0, view);
                }
            });
        } else {
            fancyButton = null;
        }
        this.f = fancyButton;
        Picker picker2 = this.e;
        if (picker2 != null) {
            picker2.setNestedScrollable(true);
        }
        Picker picker3 = this.e;
        if (picker3 != null) {
            picker3.registerGlobalLayoutListener((RelativeLayout) viewInflate.findViewById(R.id.main_container), textView, textView2, this.f, this.e, Degrees.a(Degrees.a(getContext())));
        }
        return viewInflate;
    }

    @Override // co.ujet.android.app.common.BaseFragment
    public final void onDestroyView() {
        super.onDestroyView();
        Picker picker = this.e;
        if (picker != null) {
            picker.clearResources();
        }
        this.e = null;
        this.f = null;
    }

    @Override // co.ujet.android.app.common.BaseFragment
    public final void onResume() {
        super.onResume();
        LanguagePresenter languagePresenter = this.h;
        if (languagePresenter != null) {
            languagePresenter.b();
        }
        q0();
    }

    public final void onSaveInstanceState(Bundle bundle) {
        Intrinsics.checkNotNullParameter(bundle, "outState");
        bundle.putString("SELECTED_LANGUAGE_INDEX_KEY", this.g);
        super.onSaveInstanceState(bundle);
    }

    public final void q0() {
        View view = getView();
        if (view != null) {
            view.post(new Runnable() { // from class: co.ujet.android.clean.presentation.language.LanguageFragment$$ExternalSyntheticLambda1
                @Override // java.lang.Runnable
                public final void run() {
                    LanguageFragment.a(this.f$0);
                }
            });
        }
    }

    public static final void a(LanguageFragment languageFragment, View view) {
        Intrinsics.checkNotNullParameter(languageFragment, "this$0");
        final LanguagePresenter languagePresenter = languageFragment.h;
        if (languagePresenter != null) {
            String str = languagePresenter.b;
            languagePresenter.h = str;
            languagePresenter.d.a(languagePresenter.g, new SaveUserPreferredLanguage.RequestValues(str), new UseCase.UseCaseCallback<SaveUserPreferredLanguage.ResponseValue>() { // from class: co.ujet.android.clean.presentation.language.LanguagePresenter$onSelectClicked$1
                @Override // co.ujet.android.clean.domain.UseCase.UseCaseCallback
                public final void a(Object obj) {
                    Intrinsics.checkNotNullParameter((SaveUserPreferredLanguage.ResponseValue) obj, "response");
                    LanguagePresenter languagePresenter2 = languagePresenter;
                    languagePresenter2.a.setUserPreferredLanguage(languagePresenter2.h);
                    if (languagePresenter.c.isActive()) {
                        LanguagePresenter languagePresenter3 = languagePresenter;
                        languagePresenter3.c.d(languagePresenter3.b);
                        languagePresenter.c.B();
                    }
                }

                @Override // co.ujet.android.clean.domain.UseCase.UseCaseCallback
                public final void onError() {
                    if (languagePresenter.c.isActive()) {
                        languagePresenter.c.B();
                    }
                }
            });
        }
    }

    public static final int a(Function2 function2, Object obj, Object obj2) {
        Intrinsics.checkNotNullParameter(function2, "$tmp0");
        return ((Number) function2.invoke(obj, obj2)).intValue();
    }

    @Override // co.ujet.android.clean.presentation.language.LanguageContract.View
    public final void a(List list, String str) {
        Intrinsics.checkNotNullParameter(list, "languageCodes");
        Intrinsics.checkNotNullParameter(str, "selectedCode");
        c(list);
        int iIndexOf = this.i.indexOf(str);
        if (iIndexOf == -1) {
            iIndexOf = 0;
        }
        Picker picker = this.e;
        if (picker != null) {
            picker.setSettings(new PickerSettings.Builder().withItems(this.j, iIndexOf).withBackgroundColor(p0().getPickerBackgroundColor()).build(), this.f);
        }
        UjetStyle ujetStyleP0 = p0();
        Picker picker2 = this.e;
        if (picker2 == null) {
            return;
        }
        UjetViewStyler.stylePickerView(ujetStyleP0, picker2);
    }
}
