package co.ujet.android.smartaction.ui.text;

import co.ujet.android.smartaction.manager.SmartActionManager;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes2.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0000\u0018\u00002\u00020\u0001:\u0001\u0002¨\u0006\u0003"}, d2 = {"Lco/ujet/android/smartaction/ui/text/TextRequestPresenter;", "Lco/ujet/android/smartaction/ui/text/TextRequestContract$Presenter;", "Companion", "ujet_basicRelease"}, k = 1, mv = {1, 8, 0})
@SourceDebugExtension({"SMAP\nTextRequestPresenter.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TextRequestPresenter.kt\nco/ujet/android/smartaction/ui/text/TextRequestPresenter\n+ 2 Strings.kt\nkotlin/text/StringsKt__StringsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,60:1\n108#2:61\n80#2,22:62\n1#3:84\n*S KotlinDebug\n*F\n+ 1 TextRequestPresenter.kt\nco/ujet/android/smartaction/ui/text/TextRequestPresenter\n*L\n24#1:61\n24#1:62,22\n*E\n"})
public final class TextRequestPresenter implements TextRequestContract.Presenter {
    public final TextRequestContract.View a;
    public final boolean b;
    public String c;

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"Lco/ujet/android/smartaction/ui/text/TextRequestPresenter$Companion;", "", "", "MAX_INPUT_LENGTH", "I", "ujet_basicRelease"}, k = 1, mv = {1, 8, 0})
    public static final class Companion {
    }

    public TextRequestPresenter(TextRequestContract.View view, boolean z) {
        Intrinsics.checkNotNullParameter(view, "view");
        this.a = view;
        this.b = z;
    }

    public final void a() {
        String str = this.c;
        if (str == null || str.length() == 0) {
            String strG = SmartActionManager.g();
            this.c = strG;
            this.a.E(strG);
        }
    }
}
