package com.disney.wdpro.flutter.park.fragments;

import android.net.Uri;
import android.os.Bundle;
import com.disney.wdpro.commons.deeplink.q;
import com.disney.wdpro.flutter.commons.FlutterParkEngineManager;
import com.disney.wdpro.flutter.commons.fragments.BaseFlutterTabFragment;
import com.disney.wdpro.flutter.park.fragments.SearchScreenFlutterFragment;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;
import io.flutter.embedding.android.FlutterFragment;
import io.flutter.embedding.android.RenderMode;
import io.flutter.embedding.android.TransparencyMode;
import io.flutter.embedding.engine.FlutterEngine;
import io.flutter.embedding.engine.systemchannels.NavigationChannel;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import yo.a;

/* JADX INFO: loaded from: dlr-dex\classes35.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0018\u0000 \n2\u00020\u0001:\u0001\nB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0018\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u00072\u0006\u0010\b\u001a\u00020\t¨\u0006\u000b"}, d2 = {"Lcom/disney/wdpro/flutter/park/fragments/SearchScreenFlutterFragment;", "Lcom/disney/wdpro/flutter/commons/fragments/BaseFlutterTabFragment;", "<init>", "()V", "showSearchFromDeepLink", "", "searchTerm", "", "withExplore", "", "Companion", "flutter-park-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@Instrumented
public final class SearchScreenFlutterFragment extends BaseFlutterTabFragment {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @NotNull
    public static final String EXPERIENCE_ENTRY_POINT = "experience";

    @NotNull
    public static final String EXPLORE = "explore";

    @NotNull
    public static final String SEARCH_TERM = "term";

    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0012\u0010\b\u001a\u00020\t2\b\u0010\n\u001a\u0004\u0018\u00010\u0005H\u0002J\u0012\u0010\u000b\u001a\u00020\t*\u00020\t2\u0006\u0010\u000b\u001a\u00020\fJ \u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u00102\b\u0010\n\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u000b\u001a\u00020\fR\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0011"}, d2 = {"Lcom/disney/wdpro/flutter/park/fragments/SearchScreenFlutterFragment$Companion;", "", "<init>", "()V", "EXPERIENCE_ENTRY_POINT", "", "SEARCH_TERM", "EXPLORE", "buildSearchRoute", "Landroid/net/Uri;", "searchTerm", "withExplore", "", "newInstance", "Lcom/disney/wdpro/flutter/park/fragments/SearchScreenFlutterFragment;", "flutterEngineManager", "Lcom/disney/wdpro/flutter/commons/FlutterParkEngineManager;", "flutter-park-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nSearchScreenFlutterFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SearchScreenFlutterFragment.kt\ncom/disney/wdpro/flutter/park/fragments/SearchScreenFlutterFragment$Companion\n+ 2 Uri.kt\nandroidx/core/net/UriKt\n*L\n1#1,73:1\n29#2:74\n*S KotlinDebug\n*F\n+ 1 SearchScreenFlutterFragment.kt\ncom/disney/wdpro/flutter/park/fragments/SearchScreenFlutterFragment$Companion\n*L\n28#1:74\n*E\n"})
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final Uri buildSearchRoute(String searchTerm) {
            Uri.Builder builderBuildUpon = Uri.parse("/" + q.SEARCH.getLink()).buildUpon();
            if (searchTerm != null) {
                builderBuildUpon.appendQueryParameter("term", searchTerm);
            }
            Uri uriBuild = builderBuildUpon.build();
            Intrinsics.checkNotNullExpressionValue(uriBuild, "build(...)");
            return uriBuild;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit newInstance$lambda$0(Ref.ObjectRef objectRef, String str, String str2, boolean z, FlutterEngine flutterEngine) {
            Intrinsics.checkNotNullParameter(flutterEngine, "engine");
            FlutterFragment flutterFragmentBuild = new FlutterFragment.CachedEngineFragmentBuilder(SearchScreenFlutterFragment.class, str).renderMode(RenderMode.texture).transparencyMode(TransparencyMode.transparent).shouldAttachEngineToActivity(true).shouldDelayFirstAndroidViewDraw(false).destroyEngineWithFragment(false).shouldAutomaticallyHandleOnBackPressed(true).build();
            Intrinsics.checkNotNullExpressionValue(flutterFragmentBuild, "build(...)");
            objectRef.element = flutterFragmentBuild;
            Bundle arguments = ((SearchScreenFlutterFragment) flutterFragmentBuild).getArguments();
            if (arguments != null) {
                arguments.putString(a.DART_ENTRY_POINT, "experience");
            }
            Bundle arguments2 = ((SearchScreenFlutterFragment) objectRef.element).getArguments();
            if (arguments2 != null) {
                arguments2.putString(a.INITIAL_ROUTE, str2);
            }
            if (!z) {
                StringBuilder sb = new StringBuilder();
                sb.append("Pushing route: ");
                sb.append(str2);
                flutterEngine.getNavigationChannel().pushRoute(str2);
                StringBuilder sb2 = new StringBuilder();
                sb2.append("Pushed route: ");
                sb2.append(str2);
            }
            return Unit.INSTANCE;
        }

        @NotNull
        public final SearchScreenFlutterFragment newInstance(@NotNull FlutterParkEngineManager flutterEngineManager, @Nullable String searchTerm, boolean withExplore) {
            Intrinsics.checkNotNullParameter(flutterEngineManager, "flutterEngineManager");
            Uri uriBuildSearchRoute = buildSearchRoute(searchTerm);
            a aVar = a.INSTANCE;
            String string = uriBuildSearchRoute.toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            final String strB = aVar.b(string);
            final Ref.ObjectRef objectRef = new Ref.ObjectRef();
            objectRef.element = new SearchScreenFlutterFragment();
            final String string2 = withExplore(uriBuildSearchRoute, withExplore).toString();
            Intrinsics.checkNotNullExpressionValue(string2, "toString(...)");
            final boolean zHasCachedEngine = flutterEngineManager.hasCachedEngine(strB);
            flutterEngineManager.createEngine(strB, "experience", string2, new Function1() { // from class: bp.c
                public final Object invoke(Object obj) {
                    return SearchScreenFlutterFragment.Companion.newInstance$lambda$0(objectRef, strB, string2, zHasCachedEngine, (FlutterEngine) obj);
                }
            });
            Object obj = objectRef.element;
            Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type com.disney.wdpro.flutter.park.fragments.SearchScreenFlutterFragment");
            return (SearchScreenFlutterFragment) obj;
        }

        @NotNull
        public final Uri withExplore(@NotNull Uri uri, boolean z) {
            Intrinsics.checkNotNullParameter(uri, "<this>");
            Uri uriBuild = uri.buildUpon().appendQueryParameter(SearchScreenFlutterFragment.EXPLORE, String.valueOf(z)).build();
            Intrinsics.checkNotNullExpressionValue(uriBuild, "build(...)");
            return uriBuild;
        }

        private Companion() {
        }
    }

    public final void showSearchFromDeepLink(@Nullable String searchTerm, boolean withExplore) {
        NavigationChannel navigationChannel;
        Companion companion = INSTANCE;
        String string = companion.withExplore(companion.buildSearchRoute(searchTerm), withExplore).toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        FlutterEngine flutterEngine = getFlutterEngine();
        if (flutterEngine != null && (navigationChannel = flutterEngine.getNavigationChannel()) != null) {
            navigationChannel.pushRoute(string);
        }
        LogInstrumentation.i("NATIVE_DEBUG", "(Search from deeplink) => Pushed route: " + string);
    }
}
