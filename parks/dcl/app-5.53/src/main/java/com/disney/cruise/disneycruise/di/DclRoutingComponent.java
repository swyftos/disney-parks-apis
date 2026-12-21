package com.disney.cruise.disneycruise.di;

import com.couchbase.lite.internal.core.C4Constants;
import com.disney.wdpro.aligator.Navigator;
import dagger.Component;
import javax.inject.Named;
import kotlin.Metadata;

/* JADX INFO: compiled from: DclRoutingComponent.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
@Component(modules = {DclRoutingModule.class})
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\bg\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H'ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u0004À\u0006\u0001"}, d2 = {"Lcom/disney/cruise/disneycruise/di/DclRoutingComponent;", "", "provideNavigationListener", "Lcom/disney/wdpro/aligator/Navigator$NavigationListener;", "disney-dcl_release"}, k = 1, mv = {2, 1, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public interface DclRoutingComponent {
    @Named("OnBoardNavListener")
    Navigator.NavigationListener provideNavigationListener();
}
