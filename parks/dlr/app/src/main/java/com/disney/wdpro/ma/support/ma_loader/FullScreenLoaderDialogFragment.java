package com.disney.wdpro.ma.support.ma_loader;

import android.app.Dialog;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.fragment.app.l;
import androidx.fragment.app.r;
import com.disney.wdpro.ma.support.assets.MAAssetType;
import com.disney.wdpro.ma.support.assets.view.MAAssetView;
import com.disney.wdpro.ma.support.images.MADrawable;
import com.disney.wdpro.ma.support.images.drawable.spec.factory.MADrawableFactoryProvider;
import com.disney.wdpro.ma.support.ma_loader.databinding.FragmentFullScreenLoaderBinding;
import com.newrelic.agent.android.api.v2.TraceFieldInterface;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.tracing.Trace;
import com.newrelic.agent.android.tracing.TraceMachine;
import java.util.ArrayList;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import m4.d;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes18.dex */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\b\u0007\u0018\u0000  2\u00020\u0001:\u0002! B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bJ+\u0010\u000e\u001a\u00020\r2\u0006\u0010\n\u001a\u00020\t2\b\u0010\f\u001a\u0004\u0018\u00010\u000b2\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ!\u0010\u0011\u001a\u00020\u00062\u0006\u0010\u0010\u001a\u00020\r2\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u0019\u0010\u0014\u001a\u00020\u00132\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\u0019\u0010\u0016\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0017¢\u0006\u0004\b\u0016\u0010\bR\u0016\u0010\u0018\u001a\u00020\u00178\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019R\u0018\u0010\u001b\u001a\u0004\u0018\u00010\u001a8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001b\u0010\u001cR\u0014\u0010\u001f\u001a\u00020\u001a8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u001d\u0010\u001e¨\u0006\""}, d2 = {"Lcom/disney/wdpro/ma/support/ma_loader/FullScreenLoaderDialogFragment;", "Landroidx/fragment/app/l;", "<init>", "()V", "Landroid/os/Bundle;", "savedInstanceState", "", "onCreate", "(Landroid/os/Bundle;)V", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "view", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "Landroid/app/Dialog;", "onCreateDialog", "(Landroid/os/Bundle;)Landroid/app/Dialog;", "onActivityCreated", "Lcom/disney/wdpro/ma/support/ma_loader/FullScreenLoaderDialogFragment$Config;", "config", "Lcom/disney/wdpro/ma/support/ma_loader/FullScreenLoaderDialogFragment$Config;", "Lcom/disney/wdpro/ma/support/ma_loader/databinding/FragmentFullScreenLoaderBinding;", "_binding", "Lcom/disney/wdpro/ma/support/ma_loader/databinding/FragmentFullScreenLoaderBinding;", "getBinding", "()Lcom/disney/wdpro/ma/support/ma_loader/databinding/FragmentFullScreenLoaderBinding;", "binding", "Companion", "Config", "ma-loader_release"}, k = 1, mv = {2, 2, FullScreenLoaderDialogFragment.NO_PADDING}, xi = 48)
@Deprecated(message = "Legacy MA loader. Use an in-layout overlay containing a VistaRadialLoader instead of a loader dialog (EXOPT-1188).")
@Instrumented
@SourceDebugExtension({"SMAP\nFullScreenLoaderDialogFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FullScreenLoaderDialogFragment.kt\ncom/disney/wdpro/ma/support/ma_loader/FullScreenLoaderDialogFragment\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,186:1\n1#2:187\n*E\n"})
public final class FullScreenLoaderDialogFragment extends l implements TraceFieldInterface {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @NotNull
    private static final String DEFAULT_MESSAGE = "Loading";

    @NotNull
    private static final String LOADER_CONFIG_KEY = "loaderConfigKey";
    private static final int LOADER_DEFAULT_OPACITY = 255;
    private static final int NO_PADDING = 0;

    @NotNull
    public static final String TAG = "FullScreenLoader";

    @Nullable
    private FragmentFullScreenLoaderBinding _binding;
    public Trace _nr_trace;
    private Config config;

    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH\u0007R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\fX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u000f"}, d2 = {"Lcom/disney/wdpro/ma/support/ma_loader/FullScreenLoaderDialogFragment$Companion;", "", "<init>", "()V", "TAG", "", "createNewInstance", "Lcom/disney/wdpro/ma/support/ma_loader/FullScreenLoaderDialogFragment;", "config", "Lcom/disney/wdpro/ma/support/ma_loader/FullScreenLoaderDialogFragment$Config;", "LOADER_CONFIG_KEY", "LOADER_DEFAULT_OPACITY", "", "NO_PADDING", "DEFAULT_MESSAGE", "ma-loader_release"}, k = 1, mv = {2, 2, FullScreenLoaderDialogFragment.NO_PADDING}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @JvmStatic
        @NotNull
        public final FullScreenLoaderDialogFragment createNewInstance(@NotNull Config config) {
            Intrinsics.checkNotNullParameter(config, "config");
            FullScreenLoaderDialogFragment fullScreenLoaderDialogFragment = new FullScreenLoaderDialogFragment();
            Bundle bundle = new Bundle();
            bundle.putParcelable(FullScreenLoaderDialogFragment.LOADER_CONFIG_KEY, config);
            fullScreenLoaderDialogFragment.setArguments(bundle);
            return fullScreenLoaderDialogFragment;
        }

        private Companion() {
        }
    }

    @JvmStatic
    @NotNull
    public static final FullScreenLoaderDialogFragment createNewInstance(@NotNull Config config) {
        return INSTANCE.createNewInstance(config);
    }

    private final FragmentFullScreenLoaderBinding getBinding() {
        FragmentFullScreenLoaderBinding fragmentFullScreenLoaderBinding = this._binding;
        if (fragmentFullScreenLoaderBinding != null) {
            return fragmentFullScreenLoaderBinding;
        }
        FragmentFullScreenLoaderBinding fragmentFullScreenLoaderBindingInflate = FragmentFullScreenLoaderBinding.inflate(getLayoutInflater());
        Intrinsics.checkNotNullExpressionValue(fragmentFullScreenLoaderBindingInflate, "inflate(...)");
        return fragmentFullScreenLoaderBindingInflate;
    }

    @Deprecated(message = "Deprecated in Java")
    public void onActivityCreated(@Nullable Bundle savedInstanceState) {
        Window window;
        WindowManager.LayoutParams attributes;
        super.onActivityCreated(savedInstanceState);
        Dialog dialog = getDialog();
        if (dialog == null || (window = dialog.getWindow()) == null || (attributes = window.getAttributes()) == null) {
            return;
        }
        Config config = this.config;
        if (config == null) {
            Intrinsics.throwUninitializedPropertyAccessException("config");
            config = null;
        }
        attributes.windowAnimations = config.getLoaderAnimationStyle();
    }

    public void onCreate(@Nullable Bundle savedInstanceState) {
        Config config;
        TraceMachine.startTracing("FullScreenLoaderDialogFragment");
        try {
            TraceMachine.enterMethod(this._nr_trace, "FullScreenLoaderDialogFragment#onCreate", (ArrayList) null);
        } catch (NoSuchFieldError unused) {
            TraceMachine.enterMethod((Trace) null, "FullScreenLoaderDialogFragment#onCreate", (ArrayList) null);
        }
        super.onCreate(savedInstanceState);
        setStyle(NO_PADDING, R.style.DefaultNoTitleNoActionBarFullScreenTheme);
        setCancelable(false);
        Bundle arguments = getArguments();
        if (arguments == null || (config = (Config) arguments.getParcelable(LOADER_CONFIG_KEY)) == null) {
            config = new Config(DEFAULT_MESSAGE, NO_PADDING, NO_PADDING, NO_PADDING, NO_PADDING, NO_PADDING, NO_PADDING, null, 254, null);
        }
        this.config = config;
        TraceMachine.exitMethod();
    }

    @NotNull
    public Dialog onCreateDialog(@Nullable Bundle savedInstanceState) {
        return new Dialog(requireContext(), getTheme()) { // from class: com.disney.wdpro.ma.support.ma_loader.FullScreenLoaderDialogFragment.onCreateDialog.1
            @Override // android.app.Dialog
            @Deprecated(message = "Deprecated in Java")
            public void onBackPressed() {
                FullScreenLoaderDialogFragment.this.dismiss();
                r activity = FullScreenLoaderDialogFragment.this.getActivity();
                if (activity != null) {
                    activity.onBackPressed();
                }
            }
        };
    }

    @NotNull
    public View onCreateView(@NotNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        try {
            TraceMachine.enterMethod(this._nr_trace, "FullScreenLoaderDialogFragment#onCreateView", (ArrayList) null);
        } catch (NoSuchFieldError unused) {
            TraceMachine.enterMethod((Trace) null, "FullScreenLoaderDialogFragment#onCreateView", (ArrayList) null);
        }
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        this._binding = FragmentFullScreenLoaderBinding.inflate(inflater, container, false);
        LinearLayout root = getBinding().getRoot();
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

    public void onViewCreated(@NotNull View view, @Nullable Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(view, "view");
        super/*androidx.fragment.app.Fragment*/.onViewCreated(view, savedInstanceState);
        TextView textView = (TextView) view.findViewById(R.id.ma_loader_text);
        Config config = this.config;
        Config config2 = null;
        if (config == null) {
            Intrinsics.throwUninitializedPropertyAccessException("config");
            config = null;
        }
        textView.setTextAppearance(config.getMessageStyle());
        Config config3 = this.config;
        if (config3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("config");
            config3 = null;
        }
        int dimensionPixelSize = view.getResources().getDimensionPixelSize(config3.getLoaderPaddingFromTop());
        Config config4 = this.config;
        if (config4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("config");
            config4 = null;
        }
        textView.setPadding(NO_PADDING, dimensionPixelSize, NO_PADDING, view.getResources().getDimensionPixelSize(config4.getMessageToSpinnerSeparation()));
        Config config5 = this.config;
        if (config5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("config");
            config5 = null;
        }
        int color = androidx.core.content.a.getColor(requireContext(), config5.getBackgroundColor());
        Config config6 = this.config;
        if (config6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("config");
            config6 = null;
        }
        view.setBackgroundColor(d.l(color, config6.getBackgroundColorOpacity()));
        Config config7 = this.config;
        if (config7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("config");
            config7 = null;
        }
        String message = config7.getMessage();
        if (message != null) {
            textView.setText(message);
        }
        r activity = getActivity();
        if (activity != null) {
            getBinding().maAssetView.configure(new MAAssetView.MAAssetViewConfig(new RendererFactoryProvider(activity).getRendererFactory(), (MADrawable) null, (MADrawableFactoryProvider) null, 6, (DefaultConstructorMarker) null));
            MAAssetView mAAssetView = getBinding().maAssetView;
            Config config8 = this.config;
            if (config8 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("config");
            } else {
                config2 = config8;
            }
            mAAssetView.drawAsset(config2.getLoaderAssetType());
        }
    }

    @Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0018\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001BW\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0003\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0003\u0010\u0006\u001a\u00020\u0005\u0012\b\b\u0003\u0010\u0007\u001a\u00020\u0005\u0012\b\b\u0003\u0010\b\u001a\u00020\u0005\u0012\b\b\u0003\u0010\t\u001a\u00020\u0005\u0012\b\b\u0003\u0010\n\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u000b\u001a\u00020\f¢\u0006\u0004\b\r\u0010\u000eJ\u000b\u0010\u001a\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\u001b\u001a\u00020\u0005HÆ\u0003J\t\u0010\u001c\u001a\u00020\u0005HÆ\u0003J\t\u0010\u001d\u001a\u00020\u0005HÆ\u0003J\t\u0010\u001e\u001a\u00020\u0005HÆ\u0003J\t\u0010\u001f\u001a\u00020\u0005HÆ\u0003J\t\u0010 \u001a\u00020\u0005HÆ\u0003J\t\u0010!\u001a\u00020\fHÆ\u0003J[\u0010\"\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\b\b\u0003\u0010\u0004\u001a\u00020\u00052\b\b\u0003\u0010\u0006\u001a\u00020\u00052\b\b\u0003\u0010\u0007\u001a\u00020\u00052\b\b\u0003\u0010\b\u001a\u00020\u00052\b\b\u0003\u0010\t\u001a\u00020\u00052\b\b\u0003\u0010\n\u001a\u00020\u00052\b\b\u0002\u0010\u000b\u001a\u00020\fHÆ\u0001J\u0006\u0010#\u001a\u00020\u0005J\u0013\u0010$\u001a\u00020%2\b\u0010&\u001a\u0004\u0018\u00010'HÖ\u0003J\t\u0010(\u001a\u00020\u0005HÖ\u0001J\t\u0010)\u001a\u00020\u0003HÖ\u0001J\u0016\u0010*\u001a\u00020+2\u0006\u0010,\u001a\u00020-2\u0006\u0010.\u001a\u00020\u0005R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0012R\u0011\u0010\u0007\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0012R\u0011\u0010\b\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0012R\u0011\u0010\t\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0012R\u0011\u0010\n\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0012R\u0011\u0010\u000b\u001a\u00020\f¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019¨\u0006/"}, d2 = {"Lcom/disney/wdpro/ma/support/ma_loader/FullScreenLoaderDialogFragment$Config;", "Landroid/os/Parcelable;", "message", "", "messageStyle", "", "messageToSpinnerSeparation", "backgroundColor", "backgroundColorOpacity", "loaderPaddingFromTop", "loaderAnimationStyle", "loaderAssetType", "Lcom/disney/wdpro/ma/support/assets/MAAssetType;", "<init>", "(Ljava/lang/String;IIIIIILcom/disney/wdpro/ma/support/assets/MAAssetType;)V", "getMessage", "()Ljava/lang/String;", "getMessageStyle", "()I", "getMessageToSpinnerSeparation", "getBackgroundColor", "getBackgroundColorOpacity", "getLoaderPaddingFromTop", "getLoaderAnimationStyle", "getLoaderAssetType", "()Lcom/disney/wdpro/ma/support/assets/MAAssetType;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "copy", "describeContents", "equals", "", "other", "", "hashCode", "toString", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "ma-loader_release"}, k = 1, mv = {2, 2, FullScreenLoaderDialogFragment.NO_PADDING}, xi = 48)
    public static final /* data */ class Config implements Parcelable {

        @NotNull
        public static final Parcelable.Creator<Config> CREATOR = new Creator();
        private final int backgroundColor;
        private final int backgroundColorOpacity;
        private final int loaderAnimationStyle;

        @NotNull
        private final MAAssetType loaderAssetType;
        private final int loaderPaddingFromTop;

        @Nullable
        private final String message;
        private final int messageStyle;
        private final int messageToSpinnerSeparation;

        @Metadata(k = 3, mv = {2, 2, FullScreenLoaderDialogFragment.NO_PADDING}, xi = 48)
        public static final class Creator implements Parcelable.Creator<Config> {
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public final Config createFromParcel(Parcel parcel) {
                Intrinsics.checkNotNullParameter(parcel, "parcel");
                return new Config(parcel.readString(), parcel.readInt(), parcel.readInt(), parcel.readInt(), parcel.readInt(), parcel.readInt(), parcel.readInt(), parcel.readParcelable(Config.class.getClassLoader()));
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public final Config[] newArray(int i) {
                return new Config[i];
            }
        }

        public Config(@Nullable String str, int i, int i2, int i3, int i4, int i5, int i6, @NotNull MAAssetType mAAssetType) {
            Intrinsics.checkNotNullParameter(mAAssetType, "loaderAssetType");
            this.message = str;
            this.messageStyle = i;
            this.messageToSpinnerSeparation = i2;
            this.backgroundColor = i3;
            this.backgroundColorOpacity = i4;
            this.loaderPaddingFromTop = i5;
            this.loaderAnimationStyle = i6;
            this.loaderAssetType = mAAssetType;
        }

        public static /* synthetic */ Config copy$default(Config config, String str, int i, int i2, int i3, int i4, int i5, int i6, MAAssetType mAAssetType, int i7, Object obj) {
            if ((i7 & 1) != 0) {
                str = config.message;
            }
            if ((i7 & 2) != 0) {
                i = config.messageStyle;
            }
            if ((i7 & 4) != 0) {
                i2 = config.messageToSpinnerSeparation;
            }
            if ((i7 & 8) != 0) {
                i3 = config.backgroundColor;
            }
            if ((i7 & 16) != 0) {
                i4 = config.backgroundColorOpacity;
            }
            if ((i7 & 32) != 0) {
                i5 = config.loaderPaddingFromTop;
            }
            if ((i7 & 64) != 0) {
                i6 = config.loaderAnimationStyle;
            }
            if ((i7 & 128) != 0) {
                mAAssetType = config.loaderAssetType;
            }
            int i8 = i6;
            MAAssetType mAAssetType2 = mAAssetType;
            int i9 = i4;
            int i10 = i5;
            return config.copy(str, i, i2, i3, i9, i10, i8, mAAssetType2);
        }

        @Nullable
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getMessage() {
            return this.message;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final int getMessageStyle() {
            return this.messageStyle;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final int getMessageToSpinnerSeparation() {
            return this.messageToSpinnerSeparation;
        }

        /* JADX INFO: renamed from: component4, reason: from getter */
        public final int getBackgroundColor() {
            return this.backgroundColor;
        }

        /* JADX INFO: renamed from: component5, reason: from getter */
        public final int getBackgroundColorOpacity() {
            return this.backgroundColorOpacity;
        }

        /* JADX INFO: renamed from: component6, reason: from getter */
        public final int getLoaderPaddingFromTop() {
            return this.loaderPaddingFromTop;
        }

        /* JADX INFO: renamed from: component7, reason: from getter */
        public final int getLoaderAnimationStyle() {
            return this.loaderAnimationStyle;
        }

        @NotNull
        /* JADX INFO: renamed from: component8, reason: from getter */
        public final MAAssetType getLoaderAssetType() {
            return this.loaderAssetType;
        }

        @NotNull
        public final Config copy(@Nullable String message, int messageStyle, int messageToSpinnerSeparation, int backgroundColor, int backgroundColorOpacity, int loaderPaddingFromTop, int loaderAnimationStyle, @NotNull MAAssetType loaderAssetType) {
            Intrinsics.checkNotNullParameter(loaderAssetType, "loaderAssetType");
            return new Config(message, messageStyle, messageToSpinnerSeparation, backgroundColor, backgroundColorOpacity, loaderPaddingFromTop, loaderAnimationStyle, loaderAssetType);
        }

        @Override // android.os.Parcelable
        public final int describeContents() {
            return FullScreenLoaderDialogFragment.NO_PADDING;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Config)) {
                return false;
            }
            Config config = (Config) other;
            return Intrinsics.areEqual(this.message, config.message) && this.messageStyle == config.messageStyle && this.messageToSpinnerSeparation == config.messageToSpinnerSeparation && this.backgroundColor == config.backgroundColor && this.backgroundColorOpacity == config.backgroundColorOpacity && this.loaderPaddingFromTop == config.loaderPaddingFromTop && this.loaderAnimationStyle == config.loaderAnimationStyle && Intrinsics.areEqual(this.loaderAssetType, config.loaderAssetType);
        }

        public final int getBackgroundColor() {
            return this.backgroundColor;
        }

        public final int getBackgroundColorOpacity() {
            return this.backgroundColorOpacity;
        }

        public final int getLoaderAnimationStyle() {
            return this.loaderAnimationStyle;
        }

        @NotNull
        public final MAAssetType getLoaderAssetType() {
            return this.loaderAssetType;
        }

        public final int getLoaderPaddingFromTop() {
            return this.loaderPaddingFromTop;
        }

        @Nullable
        public final String getMessage() {
            return this.message;
        }

        public final int getMessageStyle() {
            return this.messageStyle;
        }

        public final int getMessageToSpinnerSeparation() {
            return this.messageToSpinnerSeparation;
        }

        public int hashCode() {
            String str = this.message;
            return ((((((((((((((str == null ? FullScreenLoaderDialogFragment.NO_PADDING : str.hashCode()) * 31) + Integer.hashCode(this.messageStyle)) * 31) + Integer.hashCode(this.messageToSpinnerSeparation)) * 31) + Integer.hashCode(this.backgroundColor)) * 31) + Integer.hashCode(this.backgroundColorOpacity)) * 31) + Integer.hashCode(this.loaderPaddingFromTop)) * 31) + Integer.hashCode(this.loaderAnimationStyle)) * 31) + this.loaderAssetType.hashCode();
        }

        @NotNull
        public String toString() {
            return "Config(message=" + this.message + ", messageStyle=" + this.messageStyle + ", messageToSpinnerSeparation=" + this.messageToSpinnerSeparation + ", backgroundColor=" + this.backgroundColor + ", backgroundColorOpacity=" + this.backgroundColorOpacity + ", loaderPaddingFromTop=" + this.loaderPaddingFromTop + ", loaderAnimationStyle=" + this.loaderAnimationStyle + ", loaderAssetType=" + this.loaderAssetType + ")";
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(@NotNull Parcel dest, int flags) {
            Intrinsics.checkNotNullParameter(dest, "dest");
            dest.writeString(this.message);
            dest.writeInt(this.messageStyle);
            dest.writeInt(this.messageToSpinnerSeparation);
            dest.writeInt(this.backgroundColor);
            dest.writeInt(this.backgroundColorOpacity);
            dest.writeInt(this.loaderPaddingFromTop);
            dest.writeInt(this.loaderAnimationStyle);
            dest.writeParcelable(this.loaderAssetType, flags);
        }

        public /* synthetic */ Config(String str, int i, int i2, int i3, int i4, int i5, int i6, MAAssetType mAAssetType, int i7, DefaultConstructorMarker defaultConstructorMarker) {
            this(str, (i7 & 2) != 0 ? R.style.DefaultFullScreenLoaderTextTheme : i, (i7 & 4) != 0 ? R.dimen.ma_loader_text_to_spinner_separation : i2, (i7 & 8) != 0 ? R.color.white : i3, (i7 & 16) != 0 ? FullScreenLoaderDialogFragment.LOADER_DEFAULT_OPACITY : i4, (i7 & 32) != 0 ? R.dimen.ma_loader_top_padding : i5, (i7 & 64) != 0 ? R.style.DefaultFadeinAndOutAnimation : i6, (i7 & 128) != 0 ? new MAAssetType.MALottieAsset.MALocalLottieAsset(R.raw.lottie_loader, MAAssetType.MAVideoLoopMode.LOOP) : mAAssetType);
        }
    }
}
