package com.go.disney.flutter.di;

import com.go.disney.disneycruise.chat.di.ChatComponent;
import com.go.disney.disneycruise.di.components.DclNavigationComponent;
import com.go.disney.flutter.data.sharedpreferences.ContextualDashboardPreferences;
import com.go.disney.flutter.factories.WarmUpWorkerFactory;
import com.go.disney.flutter.view.DclFlutterActivity;
import com.go.disney.flutter.view.DclFlutterBaseFragment;
import dagger.Component;
import kotlin.Metadata;

/* JADX INFO: compiled from: DclFlutterComponent.kt */
/* JADX INFO: loaded from: classes5.dex */
@Component(dependencies = {ChatComponent.class, DclNavigationComponent.class}, modules = {FlutterModule.class, FlutterDCLDeepLinksModule.class, WarmUpWorkerModule.class})
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bg\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u0007H&¢\u0006\u0004\b\u0005\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH&¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\u000e\u001a\u00020\rH&¢\u0006\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, d2 = {"Lcom/go/disney/flutter/di/DclFlutterComponent;", "", "Lcom/go/disney/flutter/view/DclFlutterActivity;", "dclFlutterActivity", "", "inject", "(Lcom/go/disney/flutter/view/DclFlutterActivity;)V", "Lcom/go/disney/flutter/view/DclFlutterBaseFragment;", "dclFlutterFragment", "(Lcom/go/disney/flutter/view/DclFlutterBaseFragment;)V", "Lcom/go/disney/flutter/factories/WarmUpWorkerFactory;", "providesWarmUpWorkerFactory", "()Lcom/go/disney/flutter/factories/WarmUpWorkerFactory;", "Lcom/go/disney/flutter/data/sharedpreferences/ContextualDashboardPreferences;", "providesContextualDashboardPreference", "()Lcom/go/disney/flutter/data/sharedpreferences/ContextualDashboardPreferences;", "dcl-flutter_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public interface DclFlutterComponent {
    void inject(DclFlutterActivity dclFlutterActivity);

    void inject(DclFlutterBaseFragment dclFlutterFragment);

    ContextualDashboardPreferences providesContextualDashboardPreference();

    WarmUpWorkerFactory providesWarmUpWorkerFactory();
}
