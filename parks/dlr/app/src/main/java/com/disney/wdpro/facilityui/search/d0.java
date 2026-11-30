package com.disney.wdpro.facilityui.search;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Rect;
import android.media.AudioManager;
import android.media.AudioRecordingConfiguration;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.Button;
import android.widget.TextView;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.u1;
import androidx.lifecycle.v1;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.aligator.NavigationEntry;
import com.disney.wdpro.facilityui.TrackeableEditText;
import com.disney.wdpro.facilityui.f2;
import com.disney.wdpro.facilityui.g2;
import com.disney.wdpro.facilityui.j2;
import com.disney.wdpro.facilityui.k2;
import com.disney.wdpro.facilityui.l2;
import com.disney.wdpro.facilityui.n2;
import com.google.android.exoplayer2.text.ttml.TtmlNode;
import com.google.android.gms.actions.SearchIntents;
import com.google.android.material.progressindicator.BaseProgressIndicator;
import com.google.android.material.progressindicator.CircularProgressIndicator;
import java.io.UnsupportedEncodingException;
import java.net.URLDecoder;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import javax.inject.Inject;
import kotlin.Function;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.JvmField;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.FunctionAdapter;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.Charsets;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes35.dex */
@Metadata(d1 = {"\u0000¾\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u0000 n2\u00020\u00012\u00020\u0002:\u0003opqB\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0006\u001a\u00020\u0005H\u0003¢\u0006\u0004\b\u0006\u0010\u0004J\u000f\u0010\u0007\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0007\u0010\u0004J\u000f\u0010\b\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\b\u0010\u0004J\u000f\u0010\t\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\t\u0010\u0004J\u0017\u0010\f\u001a\u00020\u00052\u0006\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\f\u0010\rJ\u001f\u0010\u0011\u001a\u00020\u00052\u000e\u0010\u0010\u001a\n\u0012\u0004\u0012\u00020\u000f\u0018\u00010\u000eH\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u0019\u0010\u0015\u001a\u00020\u00052\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013H\u0002¢\u0006\u0004\b\u0015\u0010\u0016J\u0017\u0010\u0018\u001a\u00020\u00052\u0006\u0010\u0017\u001a\u00020\nH\u0002¢\u0006\u0004\b\u0018\u0010\rJ\u000f\u0010\u0019\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0019\u0010\u0004J\u000f\u0010\u001a\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u001a\u0010\u0004J\u001f\u0010\u001f\u001a\u00020\u00052\u0006\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u001e\u001a\u00020\u001dH\u0016¢\u0006\u0004\b\u001f\u0010 J\u0017\u0010#\u001a\u00020\u00052\u0006\u0010\"\u001a\u00020!H\u0016¢\u0006\u0004\b#\u0010$J\u0019\u0010'\u001a\u00020\u00052\b\u0010&\u001a\u0004\u0018\u00010%H\u0016¢\u0006\u0004\b'\u0010(J-\u0010.\u001a\u0004\u0018\u00010-2\u0006\u0010*\u001a\u00020)2\b\u0010,\u001a\u0004\u0018\u00010+2\b\u0010&\u001a\u0004\u0018\u00010%H\u0016¢\u0006\u0004\b.\u0010/J\u0019\u00101\u001a\u00020\u00052\n\b\u0002\u00100\u001a\u0004\u0018\u00010\u0013¢\u0006\u0004\b1\u0010\u0016J\u000f\u00102\u001a\u00020\u0005H\u0016¢\u0006\u0004\b2\u0010\u0004J\u000f\u00103\u001a\u00020\u0005H\u0016¢\u0006\u0004\b3\u0010\u0004J\u0017\u00105\u001a\u00020\u00052\u0006\u00104\u001a\u00020\nH\u0016¢\u0006\u0004\b5\u0010\rJ\u000f\u00106\u001a\u00020\u0013H\u0016¢\u0006\u0004\b6\u00107J\u000f\u00108\u001a\u00020\u0005H\u0016¢\u0006\u0004\b8\u0010\u0004R\"\u0010:\u001a\u0002098\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b:\u0010;\u001a\u0004\b<\u0010=\"\u0004\b>\u0010?R\"\u0010A\u001a\u00020@8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\bA\u0010B\u001a\u0004\bC\u0010D\"\u0004\bE\u0010FR\u0016\u0010H\u001a\u00020G8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bH\u0010IR\u0016\u0010K\u001a\u00020J8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bK\u0010LR\u0016\u0010N\u001a\u00020M8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bN\u0010OR\u0016\u0010P\u001a\u00020-8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bP\u0010QR\u0016\u0010R\u001a\u00020-8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bR\u0010QR\u0016\u0010S\u001a\u00020-8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bS\u0010QR\u0016\u0010T\u001a\u00020-8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bT\u0010QR\u0016\u0010U\u001a\u00020-8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bU\u0010QR\u0016\u0010V\u001a\u00020-8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bV\u0010QR\u0016\u0010W\u001a\u00020-8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bW\u0010QR\u0016\u0010Y\u001a\u00020X8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bY\u0010ZR\u0016\u0010\\\u001a\u00020[8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\\\u0010]R\u0016\u0010_\u001a\u00020^8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b_\u0010`R\u0016\u0010a\u001a\u00020+8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\ba\u0010bR\u0018\u0010d\u001a\u0004\u0018\u00010c8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bd\u0010eR\u0016\u0010f\u001a\u00020\u001d8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bf\u0010gR\u0018\u0010i\u001a\u0004\u0018\u00010h8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bi\u0010jR\u0016\u0010l\u001a\u00020k8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bl\u0010m¨\u0006r"}, d2 = {"Lcom/disney/wdpro/facilityui/search/d0;", "Lcom/disney/wdpro/commons/f;", "Lcom/disney/wdpro/facilityui/search/p0$a;", "<init>", "()V", "", "q0", "A0", "B0", "setupViewObserving", "", "isShowing", "C0", "(Z)V", "", "Lro/x;", "finderItemList", "D0", "(Ljava/util/List;)V", "", "text", "F0", "(Ljava/lang/String;)V", "isLoading", "E0", "X0", "x0", "Luo/c;", SearchIntents.EXTRA_QUERY, "", "position", "B", "(Luo/c;I)V", "Landroid/content/Context;", "context", "onAttach", "(Landroid/content/Context;)V", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", TtmlNode.RUBY_CONTAINER, "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "searchTerm", "W0", "onResume", "onStop", "hidden", "onHiddenChanged", "getAnalyticsPageName", "()Ljava/lang/String;", "onDetach", "Lcom/disney/wdpro/commons/utils/l;", "glueTextUtil", "Lcom/disney/wdpro/commons/utils/l;", "getGlueTextUtil", "()Lcom/disney/wdpro/commons/utils/l;", "setGlueTextUtil", "(Lcom/disney/wdpro/commons/utils/l;)V", "Landroidx/lifecycle/u1$c;", "viewModelFactory", "Landroidx/lifecycle/u1$c;", "getViewModelFactory", "()Landroidx/lifecycle/u1$c;", "setViewModelFactory", "(Landroidx/lifecycle/u1$c;)V", "Lcom/disney/wdpro/facilityui/search/l0;", "viewModel", "Lcom/disney/wdpro/facilityui/search/l0;", "Lcom/disney/wdpro/facilityui/TrackeableEditText;", "searchTextView", "Lcom/disney/wdpro/facilityui/TrackeableEditText;", "Lcom/google/android/material/progressindicator/CircularProgressIndicator;", "loadingSpinner", "Lcom/google/android/material/progressindicator/CircularProgressIndicator;", "searchImage", "Landroid/view/View;", "viewSearchIcon", "searchXIcon", "listContainer", "bottomGradient", "cancelButton", "separator", "Landroidx/recyclerview/widget/RecyclerView;", "suggestedSearchesList", "Landroidx/recyclerview/widget/RecyclerView;", "Lcom/disney/wdpro/facilityui/search/p0;", "suggestAdapter", "Lcom/disney/wdpro/facilityui/search/p0;", "Lcom/disney/wdpro/support/views/p;", "debouncedTextWatcher", "Lcom/disney/wdpro/support/views/p;", "searchBar", "Landroid/view/ViewGroup;", "Landroidx/fragment/app/Fragment;", "listFragment", "Landroidx/fragment/app/Fragment;", "beforeMeasurement", "I", "Lim/b;", "navigator", "Lim/b;", "Lcom/disney/wdpro/facilityui/search/d0$b;", "recordingManager", "Lcom/disney/wdpro/facilityui/search/d0$b;", "Companion", "b", "c", "a", "facility-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nSearchScreenFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SearchScreenFragment.kt\ncom/disney/wdpro/facilityui/search/SearchScreenFragment\n+ 2 View.kt\nandroidx/core/view/ViewKt\n*L\n1#1,444:1\n257#2,2:445\n257#2,2:447\n257#2,2:449\n257#2,2:451\n*S KotlinDebug\n*F\n+ 1 SearchScreenFragment.kt\ncom/disney/wdpro/facilityui/search/SearchScreenFragment\n*L\n378#1:445,2\n403#1:447,2\n305#1:449,2\n314#1:451,2\n*E\n"})
public final class d0 extends com.disney.wdpro.commons.f implements p0.a {
    private static final int RESULT_DETAIL_PAGE = 1;
    private static final int RESULT_LIST_SUGGESTED = 0;

    @NotNull
    public static final String SEARCH_SCREEN_REPORTER_KEY = "searchKey";
    private int beforeMeasurement;
    private View bottomGradient;
    private View cancelButton;
    private com.disney.wdpro.support.views.p debouncedTextWatcher;

    @Inject
    public com.disney.wdpro.commons.utils.l glueTextUtil;
    private View listContainer;

    @Nullable
    private Fragment listFragment;
    private CircularProgressIndicator loadingSpinner;

    @Nullable
    private im.b navigator;
    private b recordingManager;
    private ViewGroup searchBar;
    private View searchImage;
    private TrackeableEditText searchTextView;
    private View searchXIcon;
    private View separator;
    private p0 suggestAdapter;
    private RecyclerView suggestedSearchesList;
    private l0 viewModel;

    @Inject
    public u1.c viewModelFactory;
    private View viewSearchIcon;

    @JvmField
    @NotNull
    public static final String TRACKING_SEARCH_RESULT_TIME = "SearchResultsLoadTime";

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006\bb\u0018\u0000 \u00062\u00020\u0001:\u0001\u0007J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0005\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0004¨\u0006\bÀ\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/facilityui/search/d0$b;", "", "", "connect", "()V", "disconnect", "Companion", "a", "facility-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    private interface b {

        /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
        @NotNull
        public static final Companion INSTANCE = Companion.$$INSTANCE;

        /* JADX INFO: renamed from: com.disney.wdpro.facilityui.search.d0$b$a, reason: from kotlin metadata */
        @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lcom/disney/wdpro/facilityui/search/d0$b$a;", "", "<init>", "()V", "Lcom/disney/wdpro/facilityui/search/d0;", "fragment", "Lcom/disney/wdpro/facilityui/search/d0$c;", "a", "(Lcom/disney/wdpro/facilityui/search/d0;)Lcom/disney/wdpro/facilityui/search/d0$c;", "facility-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final class Companion {
            static final /* synthetic */ Companion $$INSTANCE = new Companion();

            private Companion() {
            }

            @NotNull
            public final c a(@NotNull d0 fragment) {
                Intrinsics.checkNotNullParameter(fragment, "fragment");
                return new c(fragment);
            }
        }

        default void connect() {
        }

        default void disconnect() {
        }
    }

    @Metadata(d1 = {"\u0000\u001f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\b\u0004*\u0001\r\b\u0002\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\t\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\bR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\n\u001a\u0004\b\u000b\u0010\fR\u0014\u0010\u000e\u001a\u00020\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, d2 = {"Lcom/disney/wdpro/facilityui/search/d0$c;", "Lcom/disney/wdpro/facilityui/search/d0$b;", "Lcom/disney/wdpro/facilityui/search/d0;", "fragment", "<init>", "(Lcom/disney/wdpro/facilityui/search/d0;)V", "", "connect", "()V", "disconnect", "Lcom/disney/wdpro/facilityui/search/d0;", "a", "()Lcom/disney/wdpro/facilityui/search/d0;", "com/disney/wdpro/facilityui/search/d0$c$a", "recordingCallback", "Lcom/disney/wdpro/facilityui/search/d0$c$a;", "facility-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    private static final class c implements b {

        @NotNull
        private final d0 fragment;

        @NotNull
        private final a recordingCallback;

        @Metadata(d1 = {"\u0000\u001b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u001f\u0010\u0006\u001a\u00020\u00052\u000e\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"com/disney/wdpro/facilityui/search/d0$c$a", "Landroid/media/AudioManager$AudioRecordingCallback;", "", "Landroid/media/AudioRecordingConfiguration;", "configs", "", "onRecordingConfigChanged", "(Ljava/util/List;)V", "facility-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final class a extends AudioManager.AudioRecordingCallback {
            a() {
            }

            @Override // android.media.AudioManager.AudioRecordingCallback
            public void onRecordingConfigChanged(List<AudioRecordingConfiguration> configs) {
                super.onRecordingConfigChanged(configs);
                TrackeableEditText trackeableEditText = c.this.getFragment().searchTextView;
                l0 l0Var = null;
                if (trackeableEditText == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("searchTextView");
                    trackeableEditText = null;
                }
                if (trackeableEditText.isFocused()) {
                    l0 l0Var2 = c.this.getFragment().viewModel;
                    if (l0Var2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                    } else {
                        l0Var = l0Var2;
                    }
                    l0Var.q0(configs);
                }
            }
        }

        public c(@NotNull d0 d0Var) {
            Intrinsics.checkNotNullParameter(d0Var, "fragment");
            this.fragment = d0Var;
            this.recordingCallback = new a();
        }

        @NotNull
        /* JADX INFO: renamed from: a, reason: from getter */
        public final d0 getFragment() {
            return this.fragment;
        }

        @Override // com.disney.wdpro.facilityui.search.d0.b
        public void connect() {
            Object systemService = this.fragment.requireContext().getSystemService((Class<Object>) AudioManager.class);
            Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.media.AudioManager");
            ((AudioManager) systemService).registerAudioRecordingCallback(this.recordingCallback, new Handler(Looper.getMainLooper()));
        }

        @Override // com.disney.wdpro.facilityui.search.d0.b
        public void disconnect() {
            Object systemService = this.fragment.requireContext().getSystemService((Class<Object>) AudioManager.class);
            Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.media.AudioManager");
            ((AudioManager) systemService).unregisterAudioRecordingCallback(this.recordingCallback);
        }
    }

    @Metadata(d1 = {"\u0000\u001f\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\r\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J1\u0010\t\u001a\u00020\b2\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"com/disney/wdpro/facilityui/search/d0$d", "Lcom/disney/wdpro/support/views/p$b;", "", "text", "", TtmlNode.START, TtmlNode.ANNOTATION_POSITION_BEFORE, "count", "", "a", "(Ljava/lang/CharSequence;III)V", "facility-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class d implements com.disney.wdpro.support.views.p.b {
        d() {
        }

        public void a(CharSequence text, int start, int before, int count) {
            if (text != null) {
                l0 l0Var = d0.this.viewModel;
                if (l0Var == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                    l0Var = null;
                }
                l0Var.B0(text);
            }
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    static final class e implements androidx.lifecycle.s0, FunctionAdapter {
        private final /* synthetic */ Function1 function;

        e(Function1 function1) {
            Intrinsics.checkNotNullParameter(function1, "function");
            this.function = function1;
        }

        public final boolean equals(@Nullable Object obj) {
            if ((obj instanceof androidx.lifecycle.s0) && (obj instanceof FunctionAdapter)) {
                return Intrinsics.areEqual(getFunctionDelegate(), ((FunctionAdapter) obj).getFunctionDelegate());
            }
            return false;
        }

        @NotNull
        public final Function<?> getFunctionDelegate() {
            return this.function;
        }

        public final int hashCode() {
            return getFunctionDelegate().hashCode();
        }

        public final /* synthetic */ void onChanged(Object obj) {
            this.function.invoke(obj);
        }
    }

    public d0() {
        setScreenKey(SEARCH_SCREEN_REPORTER_KEY);
        setScreenNameAutoSent(false);
    }

    private final void A0() {
        l0 l0Var = this.viewModel;
        TrackeableEditText trackeableEditText = null;
        if (l0Var == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            l0Var = null;
        }
        l0Var.w0();
        TrackeableEditText trackeableEditText2 = this.searchTextView;
        if (trackeableEditText2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("searchTextView");
        } else {
            trackeableEditText = trackeableEditText2;
        }
        com.disney.wdpro.commons.utils.l glueTextUtil = getGlueTextUtil();
        String string = getString(n2.cb_search_field_edit_announcement);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        trackeableEditText.announceForAccessibility(glueTextUtil.c(string));
    }

    private final void B0() {
        A0();
        TrackeableEditText trackeableEditText = this.searchTextView;
        TrackeableEditText trackeableEditText2 = null;
        if (trackeableEditText == null) {
            Intrinsics.throwUninitializedPropertyAccessException("searchTextView");
            trackeableEditText = null;
        }
        trackeableEditText.requestFocus();
        TrackeableEditText trackeableEditText3 = this.searchTextView;
        if (trackeableEditText3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("searchTextView");
        } else {
            trackeableEditText2 = trackeableEditText3;
        }
        com.disney.wdpro.support.util.u.i(trackeableEditText2);
    }

    private final void C0(boolean isShowing) {
        View view = null;
        if (isShowing) {
            f.Companion companion = f.INSTANCE;
            View view2 = this.separator;
            if (view2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("separator");
                view2 = null;
            }
            View view3 = this.cancelButton;
            if (view3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("cancelButton");
            } else {
                view = view3;
            }
            Resources resources = getResources();
            Intrinsics.checkNotNullExpressionValue(resources, "getResources(...)");
            companion.c(view2, view, resources);
            return;
        }
        TrackeableEditText trackeableEditText = this.searchTextView;
        if (trackeableEditText == null) {
            Intrinsics.throwUninitializedPropertyAccessException("searchTextView");
            trackeableEditText = null;
        }
        trackeableEditText.clearFocus();
        TrackeableEditText trackeableEditText2 = this.searchTextView;
        if (trackeableEditText2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("searchTextView");
            trackeableEditText2 = null;
        }
        trackeableEditText2.sendAccessibilityEvent(8);
        f.Companion companion2 = f.INSTANCE;
        View view4 = this.separator;
        if (view4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("separator");
            view4 = null;
        }
        View view5 = this.cancelButton;
        if (view5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("cancelButton");
        } else {
            view = view5;
        }
        Resources resources2 = getResources();
        Intrinsics.checkNotNullExpressionValue(resources2, "getResources(...)");
        companion2.f(view4, view, resources2);
    }

    private final void D0(List<? extends ro.x> finderItemList) {
        View view;
        View view2 = this.bottomGradient;
        if (view2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bottomGradient");
            view2 = null;
        }
        view2.setVisibility(finderItemList != null && !finderItemList.isEmpty() ? 0 : 8);
        int i = (finderItemList == null || finderItemList.isEmpty()) ? f2.search_background_color : f2.white;
        Context context = getContext();
        if (context != null && (view = getView()) != null) {
            view.setBackgroundColor(androidx.core.content.a.getColor(context, i));
        }
        ((com.disney.wdpro.commons.f) this).crashHelper.trackTimedActionEnd(TRACKING_SEARCH_RESULT_TIME);
    }

    private final void E0(boolean isLoading) {
        View view = this.loadingSpinner;
        BaseProgressIndicator baseProgressIndicator = null;
        if (view == null) {
            Intrinsics.throwUninitializedPropertyAccessException("loadingSpinner");
            view = null;
        }
        view.setVisibility(isLoading ? 0 : 8);
        if (isLoading) {
            BaseProgressIndicator baseProgressIndicator2 = this.loadingSpinner;
            if (baseProgressIndicator2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("loadingSpinner");
            } else {
                baseProgressIndicator = baseProgressIndicator2;
            }
            baseProgressIndicator.r();
            return;
        }
        BaseProgressIndicator baseProgressIndicator3 = this.loadingSpinner;
        if (baseProgressIndicator3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("loadingSpinner");
        } else {
            baseProgressIndicator = baseProgressIndicator3;
        }
        baseProgressIndicator.j();
    }

    private final void F0(String text) {
        TrackeableEditText trackeableEditText = this.searchTextView;
        TrackeableEditText trackeableEditText2 = null;
        if (trackeableEditText == null) {
            Intrinsics.throwUninitializedPropertyAccessException("searchTextView");
            trackeableEditText = null;
        }
        if (!Intrinsics.areEqual(trackeableEditText.getText().toString(), text)) {
            TrackeableEditText trackeableEditText3 = this.searchTextView;
            if (trackeableEditText3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("searchTextView");
                trackeableEditText3 = null;
            }
            trackeableEditText3.setText(text);
        }
        if (text == null) {
            TrackeableEditText trackeableEditText4 = this.searchTextView;
            if (trackeableEditText4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("searchTextView");
                trackeableEditText4 = null;
            }
            com.disney.wdpro.commons.utils.l glueTextUtil = getGlueTextUtil();
            String string = getString(n2.cb_accessibility_text_cleared);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            trackeableEditText4.announceForAccessibility(glueTextUtil.c(string));
            TrackeableEditText trackeableEditText5 = this.searchTextView;
            if (trackeableEditText5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("searchTextView");
            } else {
                trackeableEditText2 = trackeableEditText5;
            }
            trackeableEditText2.sendAccessibilityEvent(8);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit G0(d0 d0Var, Boolean bool) {
        Intrinsics.checkNotNull(bool);
        d0Var.E0(bool.booleanValue());
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit H0(d0 d0Var, Boolean bool) {
        View view = d0Var.searchImage;
        if (view == null) {
            Intrinsics.throwUninitializedPropertyAccessException("searchImage");
            view = null;
        }
        Intrinsics.checkNotNull(bool);
        view.setVisibility(bool.booleanValue() ? 0 : 8);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void J0(d0 d0Var) {
        Resources resources;
        Rect rect = new Rect();
        View view = d0Var.suggestedSearchesList;
        p0 p0Var = null;
        if (view == null) {
            Intrinsics.throwUninitializedPropertyAccessException("suggestedSearchesList");
            view = null;
        }
        view.getWindowVisibleDisplayFrame(rect);
        if (d0Var.beforeMeasurement != rect.height()) {
            View view2 = d0Var.suggestedSearchesList;
            if (view2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("suggestedSearchesList");
                view2 = null;
            }
            ViewGroup.LayoutParams layoutParams = view2.getLayoutParams();
            Context context = d0Var.getContext();
            int dimension = (context == null || (resources = context.getResources()) == null) ? 0 : (int) resources.getDimension(g2.padding_large);
            int iHeight = rect.height();
            ViewGroup viewGroup = d0Var.searchBar;
            if (viewGroup == null) {
                Intrinsics.throwUninitializedPropertyAccessException("searchBar");
                viewGroup = null;
            }
            layoutParams.height = iHeight - (viewGroup.getHeight() + dimension);
            View view3 = d0Var.suggestedSearchesList;
            if (view3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("suggestedSearchesList");
                view3 = null;
            }
            view3.setLayoutParams(layoutParams);
            RecyclerView recyclerView = d0Var.suggestedSearchesList;
            if (recyclerView == null) {
                Intrinsics.throwUninitializedPropertyAccessException("suggestedSearchesList");
                recyclerView = null;
            }
            LinearLayoutManager layoutManager = recyclerView.getLayoutManager();
            Intrinsics.checkNotNull(layoutManager, "null cannot be cast to non-null type androidx.recyclerview.widget.LinearLayoutManager");
            int iFindLastCompletelyVisibleItemPosition = layoutManager.findLastCompletelyVisibleItemPosition();
            if (d0Var.beforeMeasurement > rect.height()) {
                p0 p0Var2 = d0Var.suggestAdapter;
                if (p0Var2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("suggestAdapter");
                    p0Var2 = null;
                }
                if (iFindLastCompletelyVisibleItemPosition == p0Var2.getItemCount() - 1) {
                    RecyclerView recyclerView2 = d0Var.suggestedSearchesList;
                    if (recyclerView2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("suggestedSearchesList");
                        recyclerView2 = null;
                    }
                    p0 p0Var3 = d0Var.suggestAdapter;
                    if (p0Var3 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("suggestAdapter");
                    } else {
                        p0Var = p0Var3;
                    }
                    recyclerView2.scrollToPosition(p0Var.getItemCount() - 1);
                }
            }
            d0Var.beforeMeasurement = rect.height();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit L0(d0 d0Var, Boolean bool) {
        if (bool == null || !bool.booleanValue()) {
            d0Var.x0();
        } else {
            d0Var.X0();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit M0(d0 d0Var, String str) {
        d0Var.F0(str);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit N0(d0 d0Var, Boolean bool) {
        TrackeableEditText trackeableEditText = d0Var.searchTextView;
        if (trackeableEditText == null) {
            Intrinsics.throwUninitializedPropertyAccessException("searchTextView");
            trackeableEditText = null;
        }
        com.disney.wdpro.support.util.u.c(trackeableEditText);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit O0(d0 d0Var, Boolean bool) {
        View view = d0Var.searchXIcon;
        if (view == null) {
            Intrinsics.throwUninitializedPropertyAccessException("searchXIcon");
            view = null;
        }
        Intrinsics.checkNotNull(bool);
        view.setVisibility(bool.booleanValue() ? 0 : 8);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit Q0(d0 d0Var, List list) {
        p0 p0Var = d0Var.suggestAdapter;
        if (p0Var == null) {
            Intrinsics.throwUninitializedPropertyAccessException("suggestAdapter");
            p0Var = null;
        }
        Intrinsics.checkNotNull(list);
        p0Var.J(list);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit R0(d0 d0Var, List list) {
        d0Var.D0(list);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit T0(d0 d0Var, Boolean bool) {
        Intrinsics.checkNotNull(bool);
        d0Var.C0(bool.booleanValue());
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit U0(d0 d0Var, NavigationEntry navigationEntry) {
        Intrinsics.checkNotNullParameter(navigationEntry, "it");
        im.b bVar = d0Var.navigator;
        l0 l0Var = null;
        if (bVar != null) {
            bVar.navigate((String) null, navigationEntry);
        }
        l0 l0Var2 = d0Var.viewModel;
        if (l0Var2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
        } else {
            l0Var = l0Var2;
        }
        l0Var.y0(1);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit V0(d0 d0Var, ArrayList arrayList) {
        Intrinsics.checkNotNull(arrayList);
        if (!arrayList.isEmpty()) {
            p0 p0Var = d0Var.suggestAdapter;
            if (p0Var == null) {
                Intrinsics.throwUninitializedPropertyAccessException("suggestAdapter");
                p0Var = null;
            }
            p0Var.I(arrayList);
        }
        return Unit.INSTANCE;
    }

    private final void X0() {
        Fragment fragment = this.listFragment;
        if (fragment != null) {
            l0 l0Var = null;
            if (fragment.isHidden()) {
                getChildFragmentManager().r().C(fragment).m();
                View view = this.suggestedSearchesList;
                if (view == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("suggestedSearchesList");
                    view = null;
                }
                view.setVisibility(4);
            }
            l0 l0Var2 = this.viewModel;
            if (l0Var2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            } else {
                l0Var = l0Var2;
            }
            l0Var.y0(0);
        }
    }

    @SuppressLint({"ClickableViewAccessibility"})
    private final void q0() {
        TrackeableEditText trackeableEditText = this.searchTextView;
        View view = null;
        if (trackeableEditText == null) {
            Intrinsics.throwUninitializedPropertyAccessException("searchTextView");
            trackeableEditText = null;
        }
        trackeableEditText.setOnEditorActionListener(new TextView.OnEditorActionListener() { // from class: com.disney.wdpro.facilityui.search.o
            @Override // android.widget.TextView.OnEditorActionListener
            public final boolean onEditorAction(TextView textView, int i, KeyEvent keyEvent) {
                return d0.r0(this.a, textView, i, keyEvent);
            }
        });
        TrackeableEditText trackeableEditText2 = this.searchTextView;
        if (trackeableEditText2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("searchTextView");
            trackeableEditText2 = null;
        }
        trackeableEditText2.setBackListener(new Function0() { // from class: com.disney.wdpro.facilityui.search.p
            public final Object invoke() {
                return d0.s0(this.a);
            }
        });
        TrackeableEditText trackeableEditText3 = this.searchTextView;
        if (trackeableEditText3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("searchTextView");
            trackeableEditText3 = null;
        }
        TextWatcher textWatcher = this.debouncedTextWatcher;
        if (textWatcher == null) {
            Intrinsics.throwUninitializedPropertyAccessException("debouncedTextWatcher");
            textWatcher = null;
        }
        trackeableEditText3.addTextChangedListener(textWatcher);
        TrackeableEditText trackeableEditText4 = this.searchTextView;
        if (trackeableEditText4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("searchTextView");
            trackeableEditText4 = null;
        }
        trackeableEditText4.setOnTouchListener(new View.OnTouchListener() { // from class: com.disney.wdpro.facilityui.search.q
            @Override // android.view.View.OnTouchListener
            public final boolean onTouch(View view2, MotionEvent motionEvent) {
                return d0.t0(this.a, view2, motionEvent);
            }
        });
        TrackeableEditText trackeableEditText5 = this.searchTextView;
        if (trackeableEditText5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("searchTextView");
            trackeableEditText5 = null;
        }
        trackeableEditText5.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.facilityui.search.r
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                d0.u0(this.a, view2);
            }
        });
        View view2 = this.viewSearchIcon;
        if (view2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewSearchIcon");
            view2 = null;
        }
        view2.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.facilityui.search.s
            @Override // android.view.View.OnClickListener
            public final void onClick(View view3) {
                d0.v0(this.a, view3);
            }
        });
        b bVar = this.recordingManager;
        if (bVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("recordingManager");
            bVar = null;
        }
        bVar.connect();
        View view3 = this.suggestedSearchesList;
        if (view3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("suggestedSearchesList");
        } else {
            view = view3;
        }
        view.setOnTouchListener(new View.OnTouchListener() { // from class: com.disney.wdpro.facilityui.search.t
            @Override // android.view.View.OnTouchListener
            public final boolean onTouch(View view4, MotionEvent motionEvent) {
                return d0.w0(this.a, view4, motionEvent);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean r0(d0 d0Var, TextView textView, int i, KeyEvent keyEvent) {
        if (i == 3) {
            TrackeableEditText trackeableEditText = d0Var.searchTextView;
            l0 l0Var = null;
            if (trackeableEditText == null) {
                Intrinsics.throwUninitializedPropertyAccessException("searchTextView");
                trackeableEditText = null;
            }
            Editable text = trackeableEditText.getText();
            Intrinsics.checkNotNullExpressionValue(text, "getText(...)");
            if (!TextUtils.isEmpty(StringsKt.trim(text))) {
                ((com.disney.wdpro.commons.f) d0Var).crashHelper.trackTimedActionStart(TRACKING_SEARCH_RESULT_TIME, (Map) null);
                l0 l0Var2 = d0Var.viewModel;
                if (l0Var2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                    l0Var2 = null;
                }
                TrackeableEditText trackeableEditText2 = d0Var.searchTextView;
                if (trackeableEditText2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("searchTextView");
                    trackeableEditText2 = null;
                }
                Editable text2 = trackeableEditText2.getText();
                Intrinsics.checkNotNullExpressionValue(text2, "getText(...)");
                l0Var2.x0(StringsKt.trim(text2).toString());
                l0 l0Var3 = d0Var.viewModel;
                if (l0Var3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                } else {
                    l0Var = l0Var3;
                }
                l0Var.y0(0);
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit s0(d0 d0Var) {
        l0 l0Var = d0Var.viewModel;
        if (l0Var == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            l0Var = null;
        }
        l0Var.l0();
        return Unit.INSTANCE;
    }

    private final void setupViewObserving() {
        l0 l0Var = this.viewModel;
        l0 l0Var2 = null;
        if (l0Var == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            l0Var = null;
        }
        l0Var.E0().observe(getViewLifecycleOwner(), new e(new Function1() { // from class: com.disney.wdpro.facilityui.search.v
            public final Object invoke(Object obj) {
                return d0.G0(this.a, (Boolean) obj);
            }
        }));
        l0 l0Var3 = this.viewModel;
        if (l0Var3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            l0Var3 = null;
        }
        l0Var3.F0().observe(getViewLifecycleOwner(), new e(new Function1() { // from class: com.disney.wdpro.facilityui.search.y
            public final Object invoke(Object obj) {
                return d0.H0(this.a, (Boolean) obj);
            }
        }));
        l0 l0Var4 = this.viewModel;
        if (l0Var4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            l0Var4 = null;
        }
        l0Var4.A0().observe(getViewLifecycleOwner(), new e(new Function1() { // from class: com.disney.wdpro.facilityui.search.z
            public final Object invoke(Object obj) {
                return d0.M0(this.a, (String) obj);
            }
        }));
        l0 l0Var5 = this.viewModel;
        if (l0Var5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            l0Var5 = null;
        }
        l0Var5.k0().observe(getViewLifecycleOwner(), new e(new Function1() { // from class: com.disney.wdpro.facilityui.search.a0
            public final Object invoke(Object obj) {
                return d0.N0(this.a, (Boolean) obj);
            }
        }));
        l0 l0Var6 = this.viewModel;
        if (l0Var6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            l0Var6 = null;
        }
        l0Var6.H0().observe(getViewLifecycleOwner(), new e(new Function1() { // from class: com.disney.wdpro.facilityui.search.b0
            public final Object invoke(Object obj) {
                return d0.O0(this.a, (Boolean) obj);
            }
        }));
        l0 l0Var7 = this.viewModel;
        if (l0Var7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            l0Var7 = null;
        }
        l0Var7.J0().observe(getViewLifecycleOwner(), new e(new Function1() { // from class: com.disney.wdpro.facilityui.search.c0
            public final Object invoke(Object obj) {
                return d0.Q0(this.a, (List) obj);
            }
        }));
        l0 l0Var8 = this.viewModel;
        if (l0Var8 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            l0Var8 = null;
        }
        l0Var8.u().observe(getViewLifecycleOwner(), new e(new Function1() { // from class: com.disney.wdpro.facilityui.search.k
            public final Object invoke(Object obj) {
                return d0.R0(this.a, (List) obj);
            }
        }));
        l0 l0Var9 = this.viewModel;
        if (l0Var9 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            l0Var9 = null;
        }
        l0Var9.C0().observe(getViewLifecycleOwner(), new e(new Function1() { // from class: com.disney.wdpro.facilityui.search.l
            public final Object invoke(Object obj) {
                return d0.T0(this.a, (Boolean) obj);
            }
        }));
        l0 l0Var10 = this.viewModel;
        if (l0Var10 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            l0Var10 = null;
        }
        l0Var10.n0().observe(this, new e(new Function1() { // from class: com.disney.wdpro.facilityui.search.m
            public final Object invoke(Object obj) {
                return d0.U0(this.a, (NavigationEntry) obj);
            }
        }));
        l0 l0Var11 = this.viewModel;
        if (l0Var11 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            l0Var11 = null;
        }
        l0Var11.u0().observe(getViewLifecycleOwner(), new e(new Function1() { // from class: com.disney.wdpro.facilityui.search.n
            public final Object invoke(Object obj) {
                return d0.V0(this.a, (ArrayList) obj);
            }
        }));
        requireActivity().getWindow().getDecorView().getViewTreeObserver().addOnGlobalLayoutListener(new ViewTreeObserver.OnGlobalLayoutListener() { // from class: com.disney.wdpro.facilityui.search.w
            @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
            public final void onGlobalLayout() {
                d0.J0(this.a);
            }
        });
        l0 l0Var12 = this.viewModel;
        if (l0Var12 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
        } else {
            l0Var2 = l0Var12;
        }
        l0Var2.G0().observe(getViewLifecycleOwner(), new e(new Function1() { // from class: com.disney.wdpro.facilityui.search.x
            public final Object invoke(Object obj) {
                return d0.L0(this.a, (Boolean) obj);
            }
        }));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean t0(d0 d0Var, View view, MotionEvent motionEvent) {
        if (motionEvent.getAction() != 1) {
            return false;
        }
        d0Var.A0();
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void u0(d0 d0Var, View view) {
        d0Var.A0();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void v0(d0 d0Var, View view) {
        d0Var.B0();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean w0(d0 d0Var, View view, MotionEvent motionEvent) {
        l0 l0Var = d0Var.viewModel;
        if (l0Var == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            l0Var = null;
        }
        l0Var.j0(true);
        return false;
    }

    private final void x0() {
        Fragment fragment = this.listFragment;
        if (fragment == null || fragment.isHidden()) {
            return;
        }
        getChildFragmentManager().r().s(fragment).m();
        View view = this.suggestedSearchesList;
        if (view == null) {
            Intrinsics.throwUninitializedPropertyAccessException("suggestedSearchesList");
            view = null;
        }
        view.setVisibility(0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void y0(d0 d0Var, View view) {
        l0 l0Var = d0Var.viewModel;
        if (l0Var == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            l0Var = null;
        }
        l0Var.a0();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void z0(d0 d0Var, View view) {
        l0 l0Var = d0Var.viewModel;
        if (l0Var == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            l0Var = null;
        }
        l0Var.Z();
    }

    @Override // com.disney.wdpro.facilityui.search.p0.a
    public void B(@NotNull uo.c query, int position) {
        Intrinsics.checkNotNullParameter(query, SearchIntents.EXTRA_QUERY);
        l0 l0Var = this.viewModel;
        if (l0Var == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            l0Var = null;
        }
        l0Var.z0(query, position);
    }

    public final void W0(@Nullable String searchTerm) throws UnsupportedEncodingException {
        if (searchTerm != null) {
            String strDecode = URLDecoder.decode(searchTerm, Charsets.UTF_8.toString());
            l0 l0Var = null;
            if (strDecode == null) {
                strDecode = null;
            }
            if (strDecode != null) {
                TrackeableEditText trackeableEditText = this.searchTextView;
                if (trackeableEditText == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("searchTextView");
                    trackeableEditText = null;
                }
                if (Intrinsics.areEqual(trackeableEditText.getText().toString(), strDecode)) {
                    return;
                }
                TrackeableEditText trackeableEditText2 = this.searchTextView;
                if (trackeableEditText2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("searchTextView");
                    trackeableEditText2 = null;
                }
                trackeableEditText2.setText(strDecode);
                l0 l0Var2 = this.viewModel;
                if (l0Var2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                } else {
                    l0Var = l0Var2;
                }
                l0Var.B0(strDecode);
                l0Var.x0(strDecode);
                l0Var.w0();
            }
        }
    }

    @NotNull
    public String getAnalyticsPageName() {
        return "ignore";
    }

    @NotNull
    public final com.disney.wdpro.commons.utils.l getGlueTextUtil() {
        com.disney.wdpro.commons.utils.l lVar = this.glueTextUtil;
        if (lVar != null) {
            return lVar;
        }
        Intrinsics.throwUninitializedPropertyAccessException("glueTextUtil");
        return null;
    }

    @NotNull
    public final u1.c getViewModelFactory() {
        u1.c cVar = this.viewModelFactory;
        if (cVar != null) {
            return cVar;
        }
        Intrinsics.throwUninitializedPropertyAccessException("viewModelFactory");
        return null;
    }

    public void onAttach(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        super.onAttach(context);
        this.navigator = (im.b) context;
    }

    public void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        this.viewModel = (l0) v1.f(requireActivity(), getViewModelFactory()).a(l0.class);
        this.recordingManager = b.INSTANCE.a(this);
    }

    @Nullable
    public View onCreateView(@NotNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        View viewInflate = inflater.inflate(l2.fragment_baymax_search_screen, container, false);
        View viewFindViewById = viewInflate.findViewById(j2.txt_searchbox);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
        TrackeableEditText trackeableEditText = (TrackeableEditText) viewFindViewById;
        this.searchTextView = trackeableEditText;
        TrackeableEditText trackeableEditText2 = null;
        if (trackeableEditText == null) {
            Intrinsics.throwUninitializedPropertyAccessException("searchTextView");
            trackeableEditText = null;
        }
        com.disney.wdpro.commons.utils.l glueTextUtil = getGlueTextUtil();
        String string = getResources().getString(n2.cb_search_tab_bar);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        trackeableEditText.setHint(glueTextUtil.c(string));
        viewInflate.findViewById(j2.img_close).setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.facilityui.search.j
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                d0.y0(this.a, view);
            }
        });
        View viewFindViewById2 = viewInflate.findViewById(j2.txt_cancel);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
        this.cancelButton = viewFindViewById2;
        if (viewFindViewById2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("cancelButton");
            viewFindViewById2 = null;
        }
        com.disney.wdpro.commons.utils.l glueTextUtil2 = getGlueTextUtil();
        String string2 = getResources().getString(n2.cb_search_cancel);
        Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
        ((Button) viewFindViewById2).setText(glueTextUtil2.c(string2));
        View view = this.cancelButton;
        if (view == null) {
            Intrinsics.throwUninitializedPropertyAccessException("cancelButton");
            view = null;
        }
        view.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.facilityui.search.u
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                d0.z0(this.a, view2);
            }
        });
        RecyclerView recyclerViewFindViewById = viewInflate.findViewById(j2.suggested_searches_list);
        Intrinsics.checkNotNullExpressionValue(recyclerViewFindViewById, "findViewById(...)");
        this.suggestedSearchesList = recyclerViewFindViewById;
        this.suggestAdapter = new p0(this);
        RecyclerView recyclerView = this.suggestedSearchesList;
        if (recyclerView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("suggestedSearchesList");
            recyclerView = null;
        }
        RecyclerView.h hVar = this.suggestAdapter;
        if (hVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("suggestAdapter");
            hVar = null;
        }
        recyclerView.setAdapter(hVar);
        RecyclerView recyclerView2 = this.suggestedSearchesList;
        if (recyclerView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("suggestedSearchesList");
            recyclerView2 = null;
        }
        recyclerView2.setLayoutManager(new LinearLayoutManager(requireContext()));
        CircularProgressIndicator circularProgressIndicatorFindViewById = viewInflate.findViewById(j2.img_search_spinner);
        Intrinsics.checkNotNullExpressionValue(circularProgressIndicatorFindViewById, "findViewById(...)");
        this.loadingSpinner = circularProgressIndicatorFindViewById;
        View viewFindViewById3 = viewInflate.findViewById(j2.img_search);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById3, "findViewById(...)");
        this.searchImage = viewFindViewById3;
        View viewFindViewById4 = viewInflate.findViewById(j2.view_search_icon);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById4, "findViewById(...)");
        this.viewSearchIcon = viewFindViewById4;
        View viewFindViewById5 = viewInflate.findViewById(j2.img_close);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById5, "findViewById(...)");
        this.searchXIcon = viewFindViewById5;
        View viewFindViewById6 = viewInflate.findViewById(j2.listContainer);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById6, "findViewById(...)");
        this.listContainer = viewFindViewById6;
        View viewFindViewById7 = viewInflate.findViewById(j2.search_bar_bottom_gradient);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById7, "findViewById(...)");
        this.bottomGradient = viewFindViewById7;
        View viewFindViewById8 = viewInflate.findViewById(j2.separator);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById8, "findViewById(...)");
        this.separator = viewFindViewById8;
        View viewFindViewById9 = viewInflate.findViewById(j2.search_bar);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById9, "findViewById(...)");
        this.searchBar = (ViewGroup) viewFindViewById9;
        androidx.lifecycle.u lifecycle = getLifecycle();
        Intrinsics.checkNotNullExpressionValue(lifecycle, "<get-lifecycle>(...)");
        this.debouncedTextWatcher = new com.disney.wdpro.support.views.p(lifecycle, new d(), 0L, 4, (DefaultConstructorMarker) null);
        q0();
        Fragment fragmentN0 = getChildFragmentManager().n0(j2.listContainer);
        this.listFragment = fragmentN0;
        if (fragmentN0 == null) {
            com.disney.wdpro.facilityui.fragments.o oVarA = com.disney.wdpro.facilityui.fragments.o.INSTANCE.a(l0.class);
            this.listFragment = oVarA;
            if (oVarA != null) {
                getChildFragmentManager().r().b(j2.listContainer, oVarA).s(oVarA).m();
            }
        }
        com.disney.wdpro.support.util.b bVarR = com.disney.wdpro.support.util.b.r(getActivity());
        TrackeableEditText trackeableEditText3 = this.searchTextView;
        if (trackeableEditText3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("searchTextView");
        } else {
            trackeableEditText2 = trackeableEditText3;
        }
        bVarR.x(trackeableEditText2, getResources().getInteger(k2.config_tooltipAnimTime));
        View viewFindViewById10 = viewInflate.findViewById(j2.search_bar);
        com.disney.wdpro.commons.utils.l glueTextUtil3 = getGlueTextUtil();
        String string3 = getResources().getString(n2.cb_accessibility_search_button);
        Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
        com.disney.wdpro.support.util.b.g(viewFindViewById10, glueTextUtil3.c(string3));
        setupViewObserving();
        return viewInflate;
    }

    public void onDetach() {
        b bVar = null;
        this.navigator = null;
        b bVar2 = this.recordingManager;
        if (bVar2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("recordingManager");
        } else {
            bVar = bVar2;
        }
        bVar.disconnect();
        super/*androidx.fragment.app.Fragment*/.onDetach();
    }

    public void onHiddenChanged(boolean hidden) {
        super.onHiddenChanged(hidden);
        l0 l0Var = null;
        if (hidden) {
            l0 l0Var2 = this.viewModel;
            if (l0Var2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            } else {
                l0Var = l0Var2;
            }
            l0Var.pause();
            return;
        }
        l0 l0Var3 = this.viewModel;
        if (l0Var3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
        } else {
            l0Var = l0Var3;
        }
        l0Var.resume();
    }

    public void onResume() {
        super.onResume();
        if (isHidden()) {
            return;
        }
        l0 l0Var = this.viewModel;
        if (l0Var == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            l0Var = null;
        }
        l0Var.resume();
    }

    public void onStop() {
        l0 l0Var = this.viewModel;
        if (l0Var == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            l0Var = null;
        }
        l0Var.pause();
        super.onStop();
    }
}
