package co.ujet.android.clean.presentation.menu;

import android.os.Bundle;
import co.ujet.android.clean.entity.menu.Menu;
import co.ujet.android.clean.presentation.BasePresenter;
import co.ujet.android.clean.presentation.BaseView;
import kotlin.Metadata;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes2.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\b`\u0018\u00002\u00020\u0001:\u0002\u0002\u0003¨\u0006\u0004"}, d2 = {"Lco/ujet/android/clean/presentation/menu/MenuContract;", "", "Presenter", "View", "ujet_basicRelease"}, k = 1, mv = {1, 8, 0}, xi = 48)
public interface MenuContract {

    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lco/ujet/android/clean/presentation/menu/MenuContract$Presenter;", "Lco/ujet/android/clean/presentation/BasePresenter;", "ujet_basicRelease"}, k = 1, mv = {1, 8, 0})
    public interface Presenter extends BasePresenter {
    }

    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lco/ujet/android/clean/presentation/menu/MenuContract$View;", "Lco/ujet/android/clean/presentation/BaseView;", "ujet_basicRelease"}, k = 1, mv = {1, 8, 0})
    public interface View extends BaseView {
        void E();

        void F(boolean z);

        void K0();

        void O1();

        void W0();

        void a(String str, Bundle bundle);

        void a(Menu[] menuArr, int i);

        boolean a(double d);

        void c(int i);

        void e();

        void finish();

        void h();

        void l(String str);

        void p();

        void q();

        void u();
    }
}
