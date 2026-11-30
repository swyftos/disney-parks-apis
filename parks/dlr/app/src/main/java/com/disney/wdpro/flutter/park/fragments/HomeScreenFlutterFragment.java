package com.disney.wdpro.flutter.park.fragments;

import android.os.Bundle;
import com.disney.wdpro.flutter.commons.FlutterParkEngineManager;
import com.disney.wdpro.flutter.commons.fragments.BaseFlutterTabFragment;
import com.disney.wdpro.flutter.park.fragments.HomeScreenFlutterFragment;
import io.flutter.embedding.android.FlutterFragment;
import io.flutter.embedding.android.RenderMode;
import io.flutter.embedding.android.TransparencyMode;
import io.flutter.embedding.engine.FlutterEngine;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import org.jetbrains.annotations.NotNull;
import yo.a;

/* JADX INFO: loaded from: dlr-dex\classes35.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u0000 \u00042\u00020\u0001:\u0001\u0004B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0005"}, d2 = {"Lcom/disney/wdpro/flutter/park/fragments/HomeScreenFlutterFragment;", "Lcom/disney/wdpro/flutter/commons/fragments/BaseFlutterTabFragment;", "<init>", "()V", "Companion", "flutter-park-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class HomeScreenFlutterFragment extends BaseFlutterTabFragment {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @NotNull
    public static final String EXPERIENCE_ENTRY_POINT = "experience";

    @NotNull
    public static final String HOME_SCREEN_ROUTE = "homescreen";

    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\nR\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u000b"}, d2 = {"Lcom/disney/wdpro/flutter/park/fragments/HomeScreenFlutterFragment$Companion;", "", "<init>", "()V", "EXPERIENCE_ENTRY_POINT", "", "HOME_SCREEN_ROUTE", "newInstance", "Lcom/disney/wdpro/flutter/park/fragments/HomeScreenFlutterFragment;", "flutterEngineManager", "Lcom/disney/wdpro/flutter/commons/FlutterParkEngineManager;", "flutter-park-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit newInstance$lambda$0(Ref.ObjectRef objectRef, String str, String str2, boolean z, FlutterEngine flutterEngine) {
            Intrinsics.checkNotNullParameter(flutterEngine, "engine");
            FlutterFragment flutterFragmentBuild = new FlutterFragment.CachedEngineFragmentBuilder(HomeScreenFlutterFragment.class, str).renderMode(RenderMode.texture).transparencyMode(TransparencyMode.transparent).shouldAttachEngineToActivity(true).shouldDelayFirstAndroidViewDraw(false).destroyEngineWithFragment(false).shouldAutomaticallyHandleOnBackPressed(true).build();
            Intrinsics.checkNotNullExpressionValue(flutterFragmentBuild, "build(...)");
            objectRef.element = flutterFragmentBuild;
            Bundle arguments = ((HomeScreenFlutterFragment) flutterFragmentBuild).getArguments();
            if (arguments != null) {
                arguments.putString(a.DART_ENTRY_POINT, "experience");
            }
            Bundle arguments2 = ((HomeScreenFlutterFragment) objectRef.element).getArguments();
            if (arguments2 != null) {
                arguments2.putString(a.INITIAL_ROUTE, str2);
            }
            if (!z) {
                flutterEngine.getNavigationChannel().pushRoute(str2);
            }
            return Unit.INSTANCE;
        }

        @NotNull
        public final HomeScreenFlutterFragment newInstance(@NotNull FlutterParkEngineManager flutterEngineManager) {
            Intrinsics.checkNotNullParameter(flutterEngineManager, "flutterEngineManager");
            final String str = "/homescreen";
            final String strB = a.INSTANCE.b("/homescreen");
            final Ref.ObjectRef objectRef = new Ref.ObjectRef();
            objectRef.element = new HomeScreenFlutterFragment();
            final boolean zHasCachedEngine = flutterEngineManager.hasCachedEngine(strB);
            flutterEngineManager.createEngine(strB, "experience", "/homescreen", new Function1() { // from class: bp.b
                public final Object invoke(Object obj) {
                    return HomeScreenFlutterFragment.Companion.newInstance$lambda$0(objectRef, strB, str, zHasCachedEngine, (FlutterEngine) obj);
                }
            });
            Object obj = objectRef.element;
            Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type com.disney.wdpro.flutter.park.fragments.HomeScreenFlutterFragment");
            return (HomeScreenFlutterFragment) obj;
        }

        private Companion() {
        }
    }
}
