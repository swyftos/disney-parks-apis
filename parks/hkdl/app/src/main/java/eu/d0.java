package eu;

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
import com.disney.id.android.tracker.OneIDTrackerEvent;
import com.disney.wdpro.aligator.NavigationEntry;
import com.disney.wdpro.facilityui.TrackeableEditText;
import com.google.android.material.progressindicator.BaseProgressIndicator;
import com.google.android.material.progressindicator.CircularProgressIndicator;
import java.io.UnsupportedEncodingException;
import java.net.URLDecoder;
import java.util.ArrayList;
import java.util.List;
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
import ls.f2;
import ls.g2;
import ls.j2;
import ls.k2;
import ls.l2;
import ls.n2;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
@Metadata(d1 = {"\u0000¾\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u0000 n2\u00020\u00012\u00020\u0002:\u0003opqB\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0006\u001a\u00020\u0005H\u0003¢\u0006\u0004\b\u0006\u0010\u0004J\u000f\u0010\u0007\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0007\u0010\u0004J\u000f\u0010\b\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\b\u0010\u0004J\u000f\u0010\t\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\t\u0010\u0004J\u0017\u0010\f\u001a\u00020\u00052\u0006\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\f\u0010\rJ\u001f\u0010\u0011\u001a\u00020\u00052\u000e\u0010\u0010\u001a\n\u0012\u0004\u0012\u00020\u000f\u0018\u00010\u000eH\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u0019\u0010\u0015\u001a\u00020\u00052\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013H\u0002¢\u0006\u0004\b\u0015\u0010\u0016J\u0017\u0010\u0018\u001a\u00020\u00052\u0006\u0010\u0017\u001a\u00020\nH\u0002¢\u0006\u0004\b\u0018\u0010\rJ\u000f\u0010\u0019\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0019\u0010\u0004J\u000f\u0010\u001a\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u001a\u0010\u0004J\u001f\u0010\u001f\u001a\u00020\u00052\u0006\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u001e\u001a\u00020\u001dH\u0016¢\u0006\u0004\b\u001f\u0010 J\u0017\u0010#\u001a\u00020\u00052\u0006\u0010\"\u001a\u00020!H\u0016¢\u0006\u0004\b#\u0010$J\u0019\u0010'\u001a\u00020\u00052\b\u0010&\u001a\u0004\u0018\u00010%H\u0016¢\u0006\u0004\b'\u0010(J-\u0010.\u001a\u0004\u0018\u00010-2\u0006\u0010*\u001a\u00020)2\b\u0010,\u001a\u0004\u0018\u00010+2\b\u0010&\u001a\u0004\u0018\u00010%H\u0016¢\u0006\u0004\b.\u0010/J\u0019\u00101\u001a\u00020\u00052\n\b\u0002\u00100\u001a\u0004\u0018\u00010\u0013¢\u0006\u0004\b1\u0010\u0016J\u000f\u00102\u001a\u00020\u0005H\u0016¢\u0006\u0004\b2\u0010\u0004J\u000f\u00103\u001a\u00020\u0005H\u0016¢\u0006\u0004\b3\u0010\u0004J\u0017\u00105\u001a\u00020\u00052\u0006\u00104\u001a\u00020\nH\u0016¢\u0006\u0004\b5\u0010\rJ\u000f\u00106\u001a\u00020\u0013H\u0016¢\u0006\u0004\b6\u00107J\u000f\u00108\u001a\u00020\u0005H\u0016¢\u0006\u0004\b8\u0010\u0004R\"\u0010:\u001a\u0002098\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b:\u0010;\u001a\u0004\b<\u0010=\"\u0004\b>\u0010?R\"\u0010A\u001a\u00020@8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\bA\u0010B\u001a\u0004\bC\u0010D\"\u0004\bE\u0010FR\u0016\u0010H\u001a\u00020G8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bH\u0010IR\u0016\u0010K\u001a\u00020J8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bK\u0010LR\u0016\u0010N\u001a\u00020M8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bN\u0010OR\u0016\u0010P\u001a\u00020-8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bP\u0010QR\u0016\u0010R\u001a\u00020-8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bR\u0010QR\u0016\u0010S\u001a\u00020-8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bS\u0010QR\u0016\u0010T\u001a\u00020-8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bT\u0010QR\u0016\u0010U\u001a\u00020-8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bU\u0010QR\u0016\u0010V\u001a\u00020-8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bV\u0010QR\u0016\u0010W\u001a\u00020-8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bW\u0010QR\u0016\u0010Y\u001a\u00020X8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bY\u0010ZR\u0016\u0010\\\u001a\u00020[8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\\\u0010]R\u0016\u0010_\u001a\u00020^8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b_\u0010`R\u0016\u0010a\u001a\u00020+8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\ba\u0010bR\u0018\u0010d\u001a\u0004\u0018\u00010c8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bd\u0010eR\u0016\u0010f\u001a\u00020\u001d8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bf\u0010gR\u0018\u0010i\u001a\u0004\u0018\u00010h8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bi\u0010jR\u0016\u0010l\u001a\u00020k8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bl\u0010m¨\u0006r"}, d2 = {"Leu/d0;", "Lcom/disney/wdpro/commons/f;", "Leu/p0$a;", "<init>", "()V", "", "L2", "W2", "X2", "c3", "", "isShowing", "Y2", "(Z)V", "", "Lau/x;", "finderItemList", "Z2", "(Ljava/util/List;)V", "", "text", "b3", "(Ljava/lang/String;)V", "isLoading", "a3", "q3", "T2", "Lfu/c;", "query", "", "position", "j2", "(Lfu/c;I)V", "Landroid/content/Context;", OneIDTrackerEvent.EVENT_PARAM_REPORTING_CONTEXT, "onAttach", "(Landroid/content/Context;)V", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "searchTerm", "p3", "onResume", "onStop", "hidden", "onHiddenChanged", "getAnalyticsPageName", "()Ljava/lang/String;", "onDetach", "Lbp/l;", "glueTextUtil", "Lbp/l;", "S2", "()Lbp/l;", "setGlueTextUtil", "(Lbp/l;)V", "Landroidx/lifecycle/u1$c;", "viewModelFactory", "Landroidx/lifecycle/u1$c;", "getViewModelFactory", "()Landroidx/lifecycle/u1$c;", "setViewModelFactory", "(Landroidx/lifecycle/u1$c;)V", "Leu/l0;", "viewModel", "Leu/l0;", "Lcom/disney/wdpro/facilityui/TrackeableEditText;", "searchTextView", "Lcom/disney/wdpro/facilityui/TrackeableEditText;", "Lcom/google/android/material/progressindicator/CircularProgressIndicator;", "loadingSpinner", "Lcom/google/android/material/progressindicator/CircularProgressIndicator;", "searchImage", "Landroid/view/View;", "viewSearchIcon", "searchXIcon", "listContainer", "bottomGradient", "cancelButton", "separator", "Landroidx/recyclerview/widget/RecyclerView;", "suggestedSearchesList", "Landroidx/recyclerview/widget/RecyclerView;", "Leu/p0;", "suggestAdapter", "Leu/p0;", "Lcom/disney/wdpro/support/views/o;", "debouncedTextWatcher", "Lcom/disney/wdpro/support/views/o;", "searchBar", "Landroid/view/ViewGroup;", "Landroidx/fragment/app/Fragment;", "listFragment", "Landroidx/fragment/app/Fragment;", "beforeMeasurement", "I", "Lvo/b;", "navigator", "Lvo/b;", "Leu/d0$b;", "recordingManager", "Leu/d0$b;", "Companion", "b", "c", "a", "facility-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nSearchScreenFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SearchScreenFragment.kt\ncom/disney/wdpro/facilityui/search/SearchScreenFragment\n+ 2 View.kt\nandroidx/core/view/ViewKt\n*L\n1#1,444:1\n257#2,2:445\n257#2,2:447\n257#2,2:449\n257#2,2:451\n*S KotlinDebug\n*F\n+ 1 SearchScreenFragment.kt\ncom/disney/wdpro/facilityui/search/SearchScreenFragment\n*L\n378#1:445,2\n403#1:447,2\n305#1:449,2\n314#1:451,2\n*E\n"})
public final class d0 extends com.disney.wdpro.commons.f implements p0.a {

    @JvmField
    public static final String TRACKING_SEARCH_RESULT_TIME = "SearchResultsLoadTime";
    private int beforeMeasurement;
    private View bottomGradient;
    private View cancelButton;
    private com.disney.wdpro.support.views.o debouncedTextWatcher;

    @Inject
    public bp.l glueTextUtil;
    private View listContainer;
    private Fragment listFragment;
    private CircularProgressIndicator loadingSpinner;
    private vo.b navigator;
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

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\bb\u0018\u0000 \u00062\u00020\u0001:\u0001\u0003J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0005\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0004¨\u0006\u0007À\u0006\u0003"}, d2 = {"Leu/d0$b;", "", "", "a", "()V", "disconnect", "Companion", "facility-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    private interface b {

        /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
        public static final Companion INSTANCE = Companion.$$INSTANCE;

        /* JADX INFO: renamed from: eu.d0$b$a, reason: from kotlin metadata */
        @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Leu/d0$b$a;", "", "<init>", "()V", "Leu/d0;", "fragment", "Leu/d0$c;", "a", "(Leu/d0;)Leu/d0$c;", "facility-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final class Companion {
            static final /* synthetic */ Companion $$INSTANCE = new Companion();

            private Companion() {
            }

            public final c a(d0 fragment) {
                Intrinsics.checkNotNullParameter(fragment, "fragment");
                return new c(fragment);
            }
        }

        default void a() {
        }

        default void disconnect() {
        }
    }

    @Metadata(d1 = {"\u0000\u001f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\b\u0004*\u0001\r\b\u0002\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\t\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\bR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\n\u001a\u0004\b\u000b\u0010\fR\u0014\u0010\u000e\u001a\u00020\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, d2 = {"Leu/d0$c;", "Leu/d0$b;", "Leu/d0;", "fragment", "<init>", "(Leu/d0;)V", "", "a", "()V", "disconnect", "Leu/d0;", "b", "()Leu/d0;", "eu/d0$c$a", "recordingCallback", "Leu/d0$c$a;", "facility-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    private static final class c implements b {
        private final d0 fragment;
        private final a recordingCallback;

        @Metadata(d1 = {"\u0000\u001b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u001f\u0010\u0006\u001a\u00020\u00052\u000e\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"eu/d0$c$a", "Landroid/media/AudioManager$AudioRecordingCallback;", "", "Landroid/media/AudioRecordingConfiguration;", "configs", "", "onRecordingConfigChanged", "(Ljava/util/List;)V", "facility-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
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
                    l0Var.B0(configs);
                }
            }
        }

        public c(d0 d0Var) {
            Intrinsics.checkNotNullParameter(d0Var, "fragment");
            this.fragment = d0Var;
            this.recordingCallback = new a();
        }

        @Override // eu.d0.b
        public void a() {
            Object systemService = this.fragment.requireContext().getSystemService((Class<Object>) AudioManager.class);
            Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.media.AudioManager");
            ((AudioManager) systemService).registerAudioRecordingCallback(this.recordingCallback, new Handler(Looper.getMainLooper()));
        }

        /* JADX INFO: renamed from: b, reason: from getter */
        public final d0 getFragment() {
            return this.fragment;
        }

        @Override // eu.d0.b
        public void disconnect() {
            Object systemService = this.fragment.requireContext().getSystemService((Class<Object>) AudioManager.class);
            Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.media.AudioManager");
            ((AudioManager) systemService).unregisterAudioRecordingCallback(this.recordingCallback);
        }
    }

    @Metadata(d1 = {"\u0000\u001f\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\r\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J1\u0010\t\u001a\u00020\b2\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"eu/d0$d", "Lcom/disney/wdpro/support/views/o$b;", "", "text", "", "start", "before", "count", "", "a", "(Ljava/lang/CharSequence;III)V", "facility-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class d implements com.disney.wdpro.support.views.o.b {
        d() {
        }

        public void a(CharSequence text, int start, int before, int count) {
            if (text != null) {
                l0 l0Var = d0.this.viewModel;
                if (l0Var == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                    l0Var = null;
                }
                l0Var.O0(text);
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

        public final boolean equals(Object obj) {
            if ((obj instanceof androidx.lifecycle.s0) && (obj instanceof FunctionAdapter)) {
                return Intrinsics.areEqual(getFunctionDelegate(), ((FunctionAdapter) obj).getFunctionDelegate());
            }
            return false;
        }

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
        setScreenKey("searchKey");
        setScreenNameAutoSent(false);
    }

    @SuppressLint({"ClickableViewAccessibility"})
    private final void L2() {
        TrackeableEditText trackeableEditText = this.searchTextView;
        View view = null;
        if (trackeableEditText == null) {
            Intrinsics.throwUninitializedPropertyAccessException("searchTextView");
            trackeableEditText = null;
        }
        trackeableEditText.setOnEditorActionListener(new TextView.OnEditorActionListener() { // from class: eu.o
            @Override // android.widget.TextView.OnEditorActionListener
            public final boolean onEditorAction(TextView textView, int i, KeyEvent keyEvent) {
                return d0.M2(this.a, textView, i, keyEvent);
            }
        });
        TrackeableEditText trackeableEditText2 = this.searchTextView;
        if (trackeableEditText2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("searchTextView");
            trackeableEditText2 = null;
        }
        trackeableEditText2.setBackListener(new Function0() { // from class: eu.p
            public final Object invoke() {
                return d0.N2(this.a);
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
        trackeableEditText4.setOnTouchListener(new View.OnTouchListener() { // from class: eu.q
            @Override // android.view.View.OnTouchListener
            public final boolean onTouch(View view2, MotionEvent motionEvent) {
                return d0.O2(this.a, view2, motionEvent);
            }
        });
        TrackeableEditText trackeableEditText5 = this.searchTextView;
        if (trackeableEditText5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("searchTextView");
            trackeableEditText5 = null;
        }
        trackeableEditText5.setOnClickListener(new View.OnClickListener() { // from class: eu.r
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                d0.P2(this.a, view2);
            }
        });
        View view2 = this.viewSearchIcon;
        if (view2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewSearchIcon");
            view2 = null;
        }
        view2.setOnClickListener(new View.OnClickListener() { // from class: eu.s
            @Override // android.view.View.OnClickListener
            public final void onClick(View view3) {
                d0.Q2(this.a, view3);
            }
        });
        b bVar = this.recordingManager;
        if (bVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("recordingManager");
            bVar = null;
        }
        bVar.a();
        View view3 = this.suggestedSearchesList;
        if (view3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("suggestedSearchesList");
        } else {
            view = view3;
        }
        view.setOnTouchListener(new View.OnTouchListener() { // from class: eu.t
            @Override // android.view.View.OnTouchListener
            public final boolean onTouch(View view4, MotionEvent motionEvent) {
                return d0.R2(this.a, view4, motionEvent);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean M2(d0 d0Var, TextView textView, int i, KeyEvent keyEvent) {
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
                d0Var.crashHelper.trackTimedActionStart(TRACKING_SEARCH_RESULT_TIME, null);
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
                l0Var2.J0(StringsKt.trim(text2).toString());
                l0 l0Var3 = d0Var.viewModel;
                if (l0Var3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                } else {
                    l0Var = l0Var3;
                }
                l0Var.K0(0);
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit N2(d0 d0Var) {
        l0 l0Var = d0Var.viewModel;
        if (l0Var == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            l0Var = null;
        }
        l0Var.x0();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean O2(d0 d0Var, View view, MotionEvent motionEvent) {
        if (motionEvent.getAction() != 1) {
            return false;
        }
        d0Var.W2();
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void P2(d0 d0Var, View view) {
        d0Var.W2();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Q2(d0 d0Var, View view) {
        d0Var.X2();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean R2(d0 d0Var, View view, MotionEvent motionEvent) {
        l0 l0Var = d0Var.viewModel;
        if (l0Var == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            l0Var = null;
        }
        l0Var.v0(true);
        return false;
    }

    private final void T2() {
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
    public static final void U2(d0 d0Var, View view) {
        l0 l0Var = d0Var.viewModel;
        if (l0Var == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            l0Var = null;
        }
        l0Var.m0();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void V2(d0 d0Var, View view) {
        l0 l0Var = d0Var.viewModel;
        if (l0Var == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            l0Var = null;
        }
        l0Var.l0();
    }

    private final void W2() {
        l0 l0Var = this.viewModel;
        TrackeableEditText trackeableEditText = null;
        if (l0Var == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            l0Var = null;
        }
        l0Var.I0();
        TrackeableEditText trackeableEditText2 = this.searchTextView;
        if (trackeableEditText2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("searchTextView");
        } else {
            trackeableEditText = trackeableEditText2;
        }
        bp.l lVarS2 = S2();
        String string = getString(n2.cb_search_field_edit_announcement);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        trackeableEditText.announceForAccessibility(lVarS2.c(string));
    }

    private final void X2() {
        W2();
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
        v80.s.i(trackeableEditText2);
    }

    private final void Y2(boolean isShowing) {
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

    private final void Z2(List<? extends au.x> finderItemList) {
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
        this.crashHelper.trackTimedActionEnd(TRACKING_SEARCH_RESULT_TIME);
    }

    private final void a3(boolean isLoading) {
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

    private final void b3(String text) {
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
            bp.l lVarS2 = S2();
            String string = getString(n2.cb_accessibility_text_cleared);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            trackeableEditText4.announceForAccessibility(lVarS2.c(string));
            TrackeableEditText trackeableEditText5 = this.searchTextView;
            if (trackeableEditText5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("searchTextView");
            } else {
                trackeableEditText2 = trackeableEditText5;
            }
            trackeableEditText2.sendAccessibilityEvent(8);
        }
    }

    private final void c3() {
        l0 l0Var = this.viewModel;
        l0 l0Var2 = null;
        if (l0Var == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            l0Var = null;
        }
        l0Var.R0().observe(getViewLifecycleOwner(), new e(new Function1() { // from class: eu.v
            public final Object invoke(Object obj) {
                return d0.d3(this.a, (Boolean) obj);
            }
        }));
        l0 l0Var3 = this.viewModel;
        if (l0Var3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            l0Var3 = null;
        }
        l0Var3.S0().observe(getViewLifecycleOwner(), new e(new Function1() { // from class: eu.y
            public final Object invoke(Object obj) {
                return d0.e3(this.a, (Boolean) obj);
            }
        }));
        l0 l0Var4 = this.viewModel;
        if (l0Var4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            l0Var4 = null;
        }
        l0Var4.N0().observe(getViewLifecycleOwner(), new e(new Function1() { // from class: eu.z
            public final Object invoke(Object obj) {
                return d0.h3(this.a, (String) obj);
            }
        }));
        l0 l0Var5 = this.viewModel;
        if (l0Var5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            l0Var5 = null;
        }
        l0Var5.w0().observe(getViewLifecycleOwner(), new e(new Function1() { // from class: eu.a0
            public final Object invoke(Object obj) {
                return d0.i3(this.a, (Boolean) obj);
            }
        }));
        l0 l0Var6 = this.viewModel;
        if (l0Var6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            l0Var6 = null;
        }
        l0Var6.U0().observe(getViewLifecycleOwner(), new e(new Function1() { // from class: eu.b0
            public final Object invoke(Object obj) {
                return d0.j3(this.a, (Boolean) obj);
            }
        }));
        l0 l0Var7 = this.viewModel;
        if (l0Var7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            l0Var7 = null;
        }
        l0Var7.V0().observe(getViewLifecycleOwner(), new e(new Function1() { // from class: eu.c0
            public final Object invoke(Object obj) {
                return d0.k3(this.a, (List) obj);
            }
        }));
        l0 l0Var8 = this.viewModel;
        if (l0Var8 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            l0Var8 = null;
        }
        l0Var8.H().observe(getViewLifecycleOwner(), new e(new Function1() { // from class: eu.k
            public final Object invoke(Object obj) {
                return d0.l3(this.a, (List) obj);
            }
        }));
        l0 l0Var9 = this.viewModel;
        if (l0Var9 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            l0Var9 = null;
        }
        l0Var9.P0().observe(getViewLifecycleOwner(), new e(new Function1() { // from class: eu.l
            public final Object invoke(Object obj) {
                return d0.m3(this.a, (Boolean) obj);
            }
        }));
        l0 l0Var10 = this.viewModel;
        if (l0Var10 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            l0Var10 = null;
        }
        l0Var10.z0().observe(this, new e(new Function1() { // from class: eu.m
            public final Object invoke(Object obj) {
                return d0.n3(this.a, (NavigationEntry) obj);
            }
        }));
        l0 l0Var11 = this.viewModel;
        if (l0Var11 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            l0Var11 = null;
        }
        l0Var11.G0().observe(getViewLifecycleOwner(), new e(new Function1() { // from class: eu.n
            public final Object invoke(Object obj) {
                return d0.o3(this.a, (ArrayList) obj);
            }
        }));
        requireActivity().getWindow().getDecorView().getViewTreeObserver().addOnGlobalLayoutListener(new ViewTreeObserver.OnGlobalLayoutListener() { // from class: eu.w
            @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
            public final void onGlobalLayout() {
                d0.f3(this.a);
            }
        });
        l0 l0Var12 = this.viewModel;
        if (l0Var12 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
        } else {
            l0Var2 = l0Var12;
        }
        l0Var2.T0().observe(getViewLifecycleOwner(), new e(new Function1() { // from class: eu.x
            public final Object invoke(Object obj) {
                return d0.g3(this.a, (Boolean) obj);
            }
        }));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit d3(d0 d0Var, Boolean bool) {
        Intrinsics.checkNotNull(bool);
        d0Var.a3(bool.booleanValue());
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit e3(d0 d0Var, Boolean bool) {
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
    public static final void f3(d0 d0Var) {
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
                    recyclerView2.K1(p0Var.getItemCount() - 1);
                }
            }
            d0Var.beforeMeasurement = rect.height();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit g3(d0 d0Var, Boolean bool) {
        if (bool == null || !bool.booleanValue()) {
            d0Var.T2();
        } else {
            d0Var.q3();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit h3(d0 d0Var, String str) {
        d0Var.b3(str);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit i3(d0 d0Var, Boolean bool) {
        TrackeableEditText trackeableEditText = d0Var.searchTextView;
        if (trackeableEditText == null) {
            Intrinsics.throwUninitializedPropertyAccessException("searchTextView");
            trackeableEditText = null;
        }
        v80.s.c(trackeableEditText);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit j3(d0 d0Var, Boolean bool) {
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
    public static final Unit k3(d0 d0Var, List list) {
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
    public static final Unit l3(d0 d0Var, List list) {
        d0Var.Z2(list);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit m3(d0 d0Var, Boolean bool) {
        Intrinsics.checkNotNull(bool);
        d0Var.Y2(bool.booleanValue());
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit n3(d0 d0Var, NavigationEntry navigationEntry) {
        Intrinsics.checkNotNullParameter(navigationEntry, "it");
        vo.b bVar = d0Var.navigator;
        l0 l0Var = null;
        if (bVar != null) {
            bVar.navigate(null, navigationEntry);
        }
        l0 l0Var2 = d0Var.viewModel;
        if (l0Var2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
        } else {
            l0Var = l0Var2;
        }
        l0Var.K0(1);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit o3(d0 d0Var, ArrayList arrayList) {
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

    private final void q3() {
        Fragment fragment = this.listFragment;
        if (fragment != null) {
            l0 l0Var = null;
            if (fragment.isHidden()) {
                getChildFragmentManager().r().B(fragment).m();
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
            l0Var.K0(0);
        }
    }

    public final bp.l S2() {
        bp.l lVar = this.glueTextUtil;
        if (lVar != null) {
            return lVar;
        }
        Intrinsics.throwUninitializedPropertyAccessException("glueTextUtil");
        return null;
    }

    @Override // com.disney.wdpro.commons.f
    public String getAnalyticsPageName() {
        return "ignore";
    }

    public final u1.c getViewModelFactory() {
        u1.c cVar = this.viewModelFactory;
        if (cVar != null) {
            return cVar;
        }
        Intrinsics.throwUninitializedPropertyAccessException("viewModelFactory");
        return null;
    }

    @Override // eu.p0.a
    public void j2(fu.c query, int position) {
        Intrinsics.checkNotNullParameter(query, "query");
        l0 l0Var = this.viewModel;
        if (l0Var == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            l0Var = null;
        }
        l0Var.M0(query, position);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.disney.wdpro.commons.f
    public void onAttach(Context context) {
        Intrinsics.checkNotNullParameter(context, OneIDTrackerEvent.EVENT_PARAM_REPORTING_CONTEXT);
        super.onAttach(context);
        this.navigator = (vo.b) context;
    }

    @Override // com.disney.wdpro.commons.f
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        this.viewModel = (l0) v1.d(requireActivity(), getViewModelFactory()).a(l0.class);
        this.recordingManager = b.INSTANCE.a(this);
    }

    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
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
        bp.l lVarS2 = S2();
        String string = getResources().getString(n2.cb_search_tab_bar);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        trackeableEditText.setHint(lVarS2.c(string));
        viewInflate.findViewById(j2.img_close).setOnClickListener(new View.OnClickListener() { // from class: eu.j
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                d0.U2(this.a, view);
            }
        });
        View viewFindViewById2 = viewInflate.findViewById(j2.txt_cancel);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
        this.cancelButton = viewFindViewById2;
        if (viewFindViewById2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("cancelButton");
            viewFindViewById2 = null;
        }
        bp.l lVarS3 = S2();
        String string2 = getResources().getString(n2.cb_search_cancel);
        Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
        ((Button) viewFindViewById2).setText(lVarS3.c(string2));
        View view = this.cancelButton;
        if (view == null) {
            Intrinsics.throwUninitializedPropertyAccessException("cancelButton");
            view = null;
        }
        view.setOnClickListener(new View.OnClickListener() { // from class: eu.u
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                d0.V2(this.a, view2);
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
        p0 p0Var = this.suggestAdapter;
        if (p0Var == null) {
            Intrinsics.throwUninitializedPropertyAccessException("suggestAdapter");
            p0Var = null;
        }
        recyclerView.setAdapter(p0Var);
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
        this.debouncedTextWatcher = new com.disney.wdpro.support.views.o(lifecycle, new d(), 0L, 4, (DefaultConstructorMarker) null);
        L2();
        Fragment fragmentN0 = getChildFragmentManager().n0(j2.listContainer);
        this.listFragment = fragmentN0;
        if (fragmentN0 == null) {
            com.disney.wdpro.facilityui.fragments.o oVarA = com.disney.wdpro.facilityui.fragments.o.INSTANCE.a(l0.class);
            this.listFragment = oVarA;
            if (oVarA != null) {
                getChildFragmentManager().r().b(j2.listContainer, oVarA).s(oVarA).m();
            }
        }
        v80.b bVarK = v80.b.k(getActivity());
        TrackeableEditText trackeableEditText3 = this.searchTextView;
        if (trackeableEditText3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("searchTextView");
        } else {
            trackeableEditText2 = trackeableEditText3;
        }
        bVarK.p(trackeableEditText2, getResources().getInteger(k2.config_tooltipAnimTime));
        View viewFindViewById10 = viewInflate.findViewById(j2.search_bar);
        bp.l lVarS4 = S2();
        String string3 = getResources().getString(n2.cb_accessibility_search_button);
        Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
        v80.b.e(viewFindViewById10, lVarS4.c(string3));
        c3();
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
        super.onDetach();
    }

    @Override // com.disney.wdpro.commons.f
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
            l0Var.A0();
            return;
        }
        l0 l0Var3 = this.viewModel;
        if (l0Var3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
        } else {
            l0Var = l0Var3;
        }
        l0Var.F0();
    }

    @Override // com.disney.wdpro.commons.f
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
        l0Var.F0();
    }

    @Override // com.disney.wdpro.commons.f
    public void onStop() {
        l0 l0Var = this.viewModel;
        if (l0Var == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            l0Var = null;
        }
        l0Var.A0();
        super.onStop();
    }

    public final void p3(String searchTerm) throws UnsupportedEncodingException {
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
                l0Var.O0(strDecode);
                l0Var.J0(strDecode);
                l0Var.I0();
            }
        }
    }
}
