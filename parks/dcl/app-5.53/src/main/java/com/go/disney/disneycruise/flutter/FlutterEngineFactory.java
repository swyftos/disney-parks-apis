package com.go.disney.disneycruise.flutter;

import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
import com.go.disney.flutter.engines.AtHomeExploreEngine;
import com.go.disney.flutter.engines.ContextualDashboardEngine;
import com.go.disney.flutter.engines.FinderSearchEngine;
import com.go.disney.flutter.engines.FlutterEngineBase;
import com.go.disney.flutter.engines.JourneyDashboardEngine;
import com.go.disney.flutter.engines.OnboardSDUIEngine;
import com.go.disney.flutter.engines.SecretSettingsEngine;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: FlutterEngineFactory.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B9\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\u0006\u0010\f\u001a\u00020\r¢\u0006\u0004\b\u000e\u0010\u000fJ\u000e\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u0013R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0014"}, d2 = {"Lcom/go/disney/disneycruise/flutter/FlutterEngineFactory;", "", "flutterManagerAtHomeExplore", "Lcom/go/disney/flutter/engines/AtHomeExploreEngine;", "flutterManagerSecretSettings", "Lcom/go/disney/flutter/engines/SecretSettingsEngine;", "flutterManagerJourneyDashboardEngine", "Lcom/go/disney/flutter/engines/JourneyDashboardEngine;", "flutterManagerDclContextualDclFlutterEngine", "Lcom/go/disney/flutter/engines/ContextualDashboardEngine;", "flutterManagerDclFinderSearchEngine", "Lcom/go/disney/flutter/engines/FinderSearchEngine;", "flutterManagerOnboardSDUIEngine", "Lcom/go/disney/flutter/engines/OnboardSDUIEngine;", "<init>", "(Lcom/go/disney/flutter/engines/AtHomeExploreEngine;Lcom/go/disney/flutter/engines/SecretSettingsEngine;Lcom/go/disney/flutter/engines/JourneyDashboardEngine;Lcom/go/disney/flutter/engines/ContextualDashboardEngine;Lcom/go/disney/flutter/engines/FinderSearchEngine;Lcom/go/disney/flutter/engines/OnboardSDUIEngine;)V", "createEngine", "Lcom/go/disney/flutter/engines/FlutterEngineBase;", "engine", "Lcom/go/disney/disneycruise/flutter/EngineType;", "dcl-flutter_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
public final class FlutterEngineFactory {
    private AtHomeExploreEngine flutterManagerAtHomeExplore;
    private ContextualDashboardEngine flutterManagerDclContextualDclFlutterEngine;
    private FinderSearchEngine flutterManagerDclFinderSearchEngine;
    private JourneyDashboardEngine flutterManagerJourneyDashboardEngine;
    private OnboardSDUIEngine flutterManagerOnboardSDUIEngine;
    private SecretSettingsEngine flutterManagerSecretSettings;

    /* JADX INFO: compiled from: FlutterEngineFactory.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[EngineType.values().length];
            try {
                iArr[EngineType.ATHOMEEXPLORE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[EngineType.SECRETSETTINGS.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[EngineType.JOURNEYDASHBOARD.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[EngineType.CONTEXTUALDASHBOARD.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[EngineType.FINDERSEARCH.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[EngineType.ONBOARDSDUI.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    @Inject
    public FlutterEngineFactory(AtHomeExploreEngine atHomeExploreEngine, SecretSettingsEngine secretSettingsEngine, JourneyDashboardEngine journeyDashboardEngine, ContextualDashboardEngine contextualDashboardEngine, FinderSearchEngine finderSearchEngine, OnboardSDUIEngine onboardSDUIEngine) {
        Intrinsics.checkNotNullParameter(atHomeExploreEngine, "flutterManagerAtHomeExplore");
        Intrinsics.checkNotNullParameter(secretSettingsEngine, "flutterManagerSecretSettings");
        Intrinsics.checkNotNullParameter(journeyDashboardEngine, "flutterManagerJourneyDashboardEngine");
        Intrinsics.checkNotNullParameter(contextualDashboardEngine, "flutterManagerDclContextualDclFlutterEngine");
        Intrinsics.checkNotNullParameter(finderSearchEngine, "flutterManagerDclFinderSearchEngine");
        Intrinsics.checkNotNullParameter(onboardSDUIEngine, "flutterManagerOnboardSDUIEngine");
        this.flutterManagerAtHomeExplore = atHomeExploreEngine;
        this.flutterManagerSecretSettings = secretSettingsEngine;
        this.flutterManagerJourneyDashboardEngine = journeyDashboardEngine;
        this.flutterManagerDclContextualDclFlutterEngine = contextualDashboardEngine;
        this.flutterManagerDclFinderSearchEngine = finderSearchEngine;
        this.flutterManagerOnboardSDUIEngine = onboardSDUIEngine;
    }

    public final FlutterEngineBase createEngine(EngineType engine) {
        Intrinsics.checkNotNullParameter(engine, "engine");
        switch (WhenMappings.$EnumSwitchMapping$0[engine.ordinal()]) {
            case 1:
                return this.flutterManagerAtHomeExplore;
            case 2:
                return this.flutterManagerSecretSettings;
            case 3:
                return this.flutterManagerJourneyDashboardEngine;
            case 4:
                return this.flutterManagerDclContextualDclFlutterEngine;
            case 5:
                return this.flutterManagerDclFinderSearchEngine;
            case 6:
                return this.flutterManagerOnboardSDUIEngine;
            default:
                throw new NoWhenBranchMatchedException();
        }
    }
}
