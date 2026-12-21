package com.disney.cruise.disneycruise.menu.di;

import com.couchbase.lite.internal.core.C4Constants;
import com.disney.cruise.disneycruise.fragments.MenuLearnMoreFragment;
import com.disney.cruise.disneycruise.viewmodels.MenuLearnMoreViewModelFactory;
import com.go.disney.disneycruise.onboard.data.local.MenuDatabase;
import com.go.disney.disneycruise.onboard.di.DclOnBoardCommonsComponent;
import dagger.Component;
import kotlin.Metadata;

/* JADX INFO: compiled from: MenuComponent.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
@Component(dependencies = {DclOnBoardCommonsComponent.class}, modules = {MenuModule.class})
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\bg\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0006\u001a\u00020\u0005H&¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\bH&¢\u0006\u0004\b\u000b\u0010\fø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\rÀ\u0006\u0001"}, d2 = {"Lcom/disney/cruise/disneycruise/menu/di/MenuComponent;", "", "Lcom/disney/cruise/disneycruise/viewmodels/MenuLearnMoreViewModelFactory;", "provideMenuLearnMoreViewModelFactory", "()Lcom/disney/cruise/disneycruise/viewmodels/MenuLearnMoreViewModelFactory;", "Lcom/go/disney/disneycruise/onboard/data/local/MenuDatabase;", "provideMenuDatabase", "()Lcom/go/disney/disneycruise/onboard/data/local/MenuDatabase;", "Lcom/disney/cruise/disneycruise/fragments/MenuLearnMoreFragment;", "menuLearnMoreFragment", "", "inject", "(Lcom/disney/cruise/disneycruise/fragments/MenuLearnMoreFragment;)V", "disney-dcl_release"}, k = 1, mv = {2, 1, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public interface MenuComponent {
    void inject(MenuLearnMoreFragment menuLearnMoreFragment);

    MenuDatabase provideMenuDatabase();

    MenuLearnMoreViewModelFactory provideMenuLearnMoreViewModelFactory();
}
