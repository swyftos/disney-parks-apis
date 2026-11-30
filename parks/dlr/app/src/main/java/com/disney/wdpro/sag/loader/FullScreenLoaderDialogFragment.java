package com.disney.wdpro.sag.loader;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.c;
import androidx.fragment.app.l;
import com.disney.wdpro.sag.R;
import com.disney.wdpro.sag.bag.adapter.MyBagItemDelegateAdapter;
import com.disney.wdpro.sag.databinding.FragmentFullscreenLoaderBinding;
import com.disney.wdpro.sag.util.ScanAndGoConstantsKt;
import com.newrelic.agent.android.api.v2.TraceFieldInterface;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.tracing.Trace;
import com.newrelic.agent.android.tracing.TraceMachine;
import java.io.Serializable;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes25.dex */
@Metadata(d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0007\b\u0007\u0018\u0000 *2\u00020\u0001:\u0002*+B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0005\u0010\u0003J\u0017\u0010\b\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\f\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\f\u0010\rJ\u0019\u0010\u0010\u001a\u00020\u00042\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J+\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0013\u001a\u00020\u00122\b\u0010\u0015\u001a\u0004\u0018\u00010\u00142\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eH\u0016¢\u0006\u0004\b\u0017\u0010\u0018J!\u0010\u001a\u001a\u00020\u00042\u0006\u0010\u0019\u001a\u00020\u00162\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eH\u0016¢\u0006\u0004\b\u001a\u0010\u001bJ\u0019\u0010\u001e\u001a\u00020\u00042\n\b\u0002\u0010\u001d\u001a\u0004\u0018\u00010\u001c¢\u0006\u0004\b\u001e\u0010\u001fR\u0016\u0010!\u001a\u00020 8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b!\u0010\"R\u0018\u0010#\u001a\u0004\u0018\u00010\u001c8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b#\u0010$R\u0018\u0010&\u001a\u0004\u0018\u00010%8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b&\u0010'R\u0018\u0010(\u001a\u0004\u0018\u00010%8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b(\u0010'R\u0018\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0007\u0010)¨\u0006,"}, d2 = {"Lcom/disney/wdpro/sag/loader/FullScreenLoaderDialogFragment;", "Landroidx/fragment/app/l;", "<init>", "()V", "", "initViews", "Lcom/disney/wdpro/sag/loader/FullScreenLoaderDialogFragment$LoaderPosition;", "loaderPosition", "setLoaderPosition", "(Lcom/disney/wdpro/sag/loader/FullScreenLoaderDialogFragment$LoaderPosition;)V", "", "bias", "setLoaderVerticalBias", "(F)V", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "view", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "", "text", "setText", "(Ljava/lang/String;)V", "Lcom/disney/wdpro/sag/databinding/FragmentFullscreenLoaderBinding;", "binding", "Lcom/disney/wdpro/sag/databinding/FragmentFullscreenLoaderBinding;", "textString", "Ljava/lang/String;", "", "resString", "Ljava/lang/Integer;", "resBackground", "Lcom/disney/wdpro/sag/loader/FullScreenLoaderDialogFragment$LoaderPosition;", "Companion", "LoaderPosition", "scan-and-go-lib_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
@Instrumented
public final class FullScreenLoaderDialogFragment extends l implements TraceFieldInterface {

    @NotNull
    private static final String ARG_LOADER_POSITION = "loader_position";

    @NotNull
    private static final String ARG_RES_BACKGROUND = "res_background";

    @NotNull
    private static final String ARG_RES_STRING = "res_string";
    private static final float BIAS_LOADER_BOTTOM = 1.0f;
    private static final float BIAS_LOADER_CENTER = 0.5f;

    @NotNull
    public static final String TAG = "FULL_SCREEN_LOADER";
    public Trace _nr_trace;
    private FragmentFullscreenLoaderBinding binding;

    @Nullable
    private LoaderPosition loaderPosition;

    @Nullable
    private Integer resBackground;

    @Nullable
    private Integer resString;

    @Nullable
    private String textString;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    @Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J/\u0010\f\u001a\u00020\r2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u000f2\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u000f2\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0012¢\u0006\u0002\u0010\u0013R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\nX\u0082T¢\u0006\u0002\n\u0000¨\u0006\u0014"}, d2 = {"Lcom/disney/wdpro/sag/loader/FullScreenLoaderDialogFragment$Companion;", "", "<init>", "()V", "TAG", "", "ARG_RES_STRING", "ARG_RES_BACKGROUND", "ARG_LOADER_POSITION", "BIAS_LOADER_CENTER", "", "BIAS_LOADER_BOTTOM", "createNewInstance", "Lcom/disney/wdpro/sag/loader/FullScreenLoaderDialogFragment;", "resString", "", "resBackground", "loaderPosition", "Lcom/disney/wdpro/sag/loader/FullScreenLoaderDialogFragment$LoaderPosition;", "(Ljava/lang/Integer;Ljava/lang/Integer;Lcom/disney/wdpro/sag/loader/FullScreenLoaderDialogFragment$LoaderPosition;)Lcom/disney/wdpro/sag/loader/FullScreenLoaderDialogFragment;", "scan-and-go-lib_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nFullScreenLoaderDialogFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FullScreenLoaderDialogFragment.kt\ncom/disney/wdpro/sag/loader/FullScreenLoaderDialogFragment$Companion\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,115:1\n1#2:116\n*E\n"})
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public static /* synthetic */ FullScreenLoaderDialogFragment createNewInstance$default(Companion companion, Integer num, Integer num2, LoaderPosition loaderPosition, int i, Object obj) {
            if ((i & 1) != 0) {
                num = null;
            }
            if ((i & 2) != 0) {
                num2 = null;
            }
            if ((i & 4) != 0) {
                loaderPosition = null;
            }
            return companion.createNewInstance(num, num2, loaderPosition);
        }

        @NotNull
        public final FullScreenLoaderDialogFragment createNewInstance(@Nullable Integer resString, @Nullable Integer resBackground, @Nullable LoaderPosition loaderPosition) {
            FullScreenLoaderDialogFragment fullScreenLoaderDialogFragment = new FullScreenLoaderDialogFragment();
            Bundle bundle = new Bundle();
            if (resString != null) {
                bundle.putInt(FullScreenLoaderDialogFragment.ARG_RES_STRING, resString.intValue());
            }
            if (resBackground != null) {
                bundle.putInt(FullScreenLoaderDialogFragment.ARG_RES_BACKGROUND, resBackground.intValue());
            }
            bundle.putSerializable(FullScreenLoaderDialogFragment.ARG_LOADER_POSITION, loaderPosition);
            fullScreenLoaderDialogFragment.setArguments(bundle);
            return fullScreenLoaderDialogFragment;
        }

        private Companion() {
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, d2 = {"Lcom/disney/wdpro/sag/loader/FullScreenLoaderDialogFragment$LoaderPosition;", "", "<init>", "(Ljava/lang/String;I)V", "CENTER", "BOTTOM", "scan-and-go-lib_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
    public enum LoaderPosition {
        CENTER,
        BOTTOM;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

        @NotNull
        public static EnumEntries<LoaderPosition> getEntries() {
            return $ENTRIES;
        }
    }

    @Metadata(k = 3, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[LoaderPosition.values().length];
            try {
                iArr[LoaderPosition.CENTER.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[LoaderPosition.BOTTOM.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    private final void initViews() throws NoWhenBranchMatchedException {
        Integer num = this.resString;
        FragmentFullscreenLoaderBinding fragmentFullscreenLoaderBinding = null;
        if (num != null) {
            String string = getString(num.intValue());
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            FragmentFullscreenLoaderBinding fragmentFullscreenLoaderBinding2 = this.binding;
            if (fragmentFullscreenLoaderBinding2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                fragmentFullscreenLoaderBinding2 = null;
            }
            fragmentFullscreenLoaderBinding2.disneyLoader.setContentDescription(getString(R.string.scanngo_accessibility_loading, new Object[]{string}));
            FragmentFullscreenLoaderBinding fragmentFullscreenLoaderBinding3 = this.binding;
            if (fragmentFullscreenLoaderBinding3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                fragmentFullscreenLoaderBinding3 = null;
            }
            fragmentFullscreenLoaderBinding3.disneyLoader.setMessage(string);
        }
        Integer num2 = this.resBackground;
        if (num2 != null) {
            int iIntValue = num2.intValue();
            FragmentFullscreenLoaderBinding fragmentFullscreenLoaderBinding4 = this.binding;
            if (fragmentFullscreenLoaderBinding4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                fragmentFullscreenLoaderBinding4 = null;
            }
            fragmentFullscreenLoaderBinding4.loaderContainer.setBackgroundResource(iIntValue);
        }
        LoaderPosition loaderPosition = this.loaderPosition;
        if (loaderPosition != null) {
            setLoaderPosition(loaderPosition);
        }
        FragmentFullscreenLoaderBinding fragmentFullscreenLoaderBinding5 = this.binding;
        if (fragmentFullscreenLoaderBinding5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            fragmentFullscreenLoaderBinding5 = null;
        }
        fragmentFullscreenLoaderBinding5.disneyLoader.sendAccessibilityEvent(8);
        String str = this.textString;
        if (str != null) {
            FragmentFullscreenLoaderBinding fragmentFullscreenLoaderBinding6 = this.binding;
            if (fragmentFullscreenLoaderBinding6 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                fragmentFullscreenLoaderBinding6 = null;
            }
            fragmentFullscreenLoaderBinding6.disneyLoader.setContentDescription(getString(R.string.scanngo_accessibility_loading, new Object[]{str}));
            FragmentFullscreenLoaderBinding fragmentFullscreenLoaderBinding7 = this.binding;
            if (fragmentFullscreenLoaderBinding7 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
            } else {
                fragmentFullscreenLoaderBinding = fragmentFullscreenLoaderBinding7;
            }
            fragmentFullscreenLoaderBinding.disneyLoader.setMessage(str);
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    private final void setLoaderPosition(LoaderPosition loaderPosition) throws NoWhenBranchMatchedException {
        int i = WhenMappings.$EnumSwitchMapping$0[loaderPosition.ordinal()];
        if (i == 1) {
            setLoaderVerticalBias(BIAS_LOADER_CENTER);
        } else {
            if (i != 2) {
                throw new NoWhenBranchMatchedException();
            }
            setLoaderVerticalBias(BIAS_LOADER_BOTTOM);
        }
    }

    private final void setLoaderVerticalBias(float bias) {
        c cVar = new c();
        FragmentFullscreenLoaderBinding fragmentFullscreenLoaderBinding = this.binding;
        FragmentFullscreenLoaderBinding fragmentFullscreenLoaderBinding2 = null;
        if (fragmentFullscreenLoaderBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            fragmentFullscreenLoaderBinding = null;
        }
        cVar.p(fragmentFullscreenLoaderBinding.loaderContainer);
        cVar.c0(R.id.disneyLoader, bias);
        FragmentFullscreenLoaderBinding fragmentFullscreenLoaderBinding3 = this.binding;
        if (fragmentFullscreenLoaderBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            fragmentFullscreenLoaderBinding2 = fragmentFullscreenLoaderBinding3;
        }
        cVar.i(fragmentFullscreenLoaderBinding2.loaderContainer);
    }

    public static /* synthetic */ void setText$default(FullScreenLoaderDialogFragment fullScreenLoaderDialogFragment, String str, int i, Object obj) {
        if ((i & 1) != 0) {
            str = null;
        }
        fullScreenLoaderDialogFragment.setText(str);
    }

    public void onCreate(@Nullable Bundle savedInstanceState) {
        TraceMachine.startTracing("FullScreenLoaderDialogFragment");
        try {
            TraceMachine.enterMethod(this._nr_trace, "FullScreenLoaderDialogFragment#onCreate", (ArrayList) null);
        } catch (NoSuchFieldError unused) {
            TraceMachine.enterMethod((Trace) null, "FullScreenLoaderDialogFragment#onCreate", (ArrayList) null);
        }
        super.onCreate(savedInstanceState);
        setStyle(1, R.style.TransparentActivityTheme);
        Bundle arguments = getArguments();
        if (arguments != null) {
            if (arguments.containsKey(ARG_RES_STRING)) {
                this.resString = Integer.valueOf(arguments.getInt(ARG_RES_STRING));
            }
            if (arguments.containsKey(ARG_RES_BACKGROUND)) {
                this.resBackground = Integer.valueOf(arguments.getInt(ARG_RES_BACKGROUND));
            }
            if (arguments.containsKey(ARG_LOADER_POSITION)) {
                Serializable serializable = arguments.getSerializable(ARG_LOADER_POSITION);
                this.loaderPosition = serializable instanceof LoaderPosition ? (LoaderPosition) serializable : null;
            }
        }
        TraceMachine.exitMethod();
    }

    @NotNull
    public View onCreateView(@NotNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        FragmentFullscreenLoaderBinding fragmentFullscreenLoaderBinding = null;
        try {
            TraceMachine.enterMethod(this._nr_trace, "FullScreenLoaderDialogFragment#onCreateView", (ArrayList) null);
        } catch (NoSuchFieldError unused) {
            TraceMachine.enterMethod((Trace) null, "FullScreenLoaderDialogFragment#onCreateView", (ArrayList) null);
        }
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        FragmentFullscreenLoaderBinding fragmentFullscreenLoaderBindingInflate = FragmentFullscreenLoaderBinding.inflate(getLayoutInflater());
        Intrinsics.checkNotNullExpressionValue(fragmentFullscreenLoaderBindingInflate, "inflate(...)");
        this.binding = fragmentFullscreenLoaderBindingInflate;
        if (fragmentFullscreenLoaderBindingInflate == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            fragmentFullscreenLoaderBinding = fragmentFullscreenLoaderBindingInflate;
        }
        ConstraintLayout root = fragmentFullscreenLoaderBinding.getRoot();
        Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
        TraceMachine.exitMethod();
        return root;
    }

    protected void onStart() {
        super.onStart();
    }

    protected void onStop() {
        super.onStop();
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public void onViewCreated(@NotNull View view, @Nullable Bundle savedInstanceState) throws NoWhenBranchMatchedException {
        Intrinsics.checkNotNullParameter(view, "view");
        super/*androidx.fragment.app.Fragment*/.onViewCreated(view, savedInstanceState);
        initViews();
    }

    public final void setText(@Nullable String text) {
        this.textString = text;
    }
}
