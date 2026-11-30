package com.disney.wdpro.ma.support.ma_loader;

import android.app.Dialog;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import androidx.fragment.app.l;
import androidx.fragment.app.r;
import com.disney.wdpro.analytics.o;
import com.disney.wdpro.ma.support.core.graphics.MAColorType;
import com.disney.wdpro.ma.support.core.result.Result;
import com.disney.wdpro.ma.support.core.result.ResultKt;
import com.disney.wdpro.ma.view_commons.opacity.MAOpacitySpec;
import com.disney.wdpro.ma.view_commons.opacity.MAOpacitySpecToPixelTransformer;
import com.disney.wdpro.ma.view_commons.opacity.MAOpacitySpecTransformer;
import com.newrelic.agent.android.api.v2.TraceFieldInterface;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.tracing.Trace;
import com.newrelic.agent.android.tracing.TraceMachine;
import java.util.ArrayList;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import m4.d;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes18.dex */
@Deprecated(message = "Legacy MA loader. Use an in-layout overlay containing a VistaRadialLoader instead of a loader dialog (EXOPT-1188).")
@Metadata(d1 = {"\u0000`\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0001\u0018\u0000 )2\u00020\u0001:\u0001)B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\b\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\b\u0010\tJ-\u0010\u0011\u001a\u0004\u0018\u00010\u00102\u0006\u0010\u000b\u001a\u00020\n2\b\u0010\r\u001a\u0004\u0018\u00010\f2\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eH\u0016¢\u0006\u0004\b\u0011\u0010\u0012J!\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0013\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eH\u0016¢\u0006\u0004\b\u0015\u0010\u0016J\u0019\u0010\u0018\u001a\u00020\u00172\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eH\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u0015\u0010\u001c\u001a\u00020\u00142\u0006\u0010\u001b\u001a\u00020\u001a¢\u0006\u0004\b\u001c\u0010\u001dJ\u000f\u0010\u001e\u001a\u00020\u0014H\u0016¢\u0006\u0004\b\u001e\u0010\u0003J\u000f\u0010\u001f\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u001f\u0010 R\u0016\u0010\"\u001a\u00020!8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\"\u0010#R\u0018\u0010\u001b\u001a\u0004\u0018\u00010\u001a8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001b\u0010$R\u001a\u0010'\u001a\b\u0012\u0004\u0012\u00020&0%8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b'\u0010(¨\u0006*"}, d2 = {"Lcom/disney/wdpro/ma/support/ma_loader/MAFullScreenLoaderFragment;", "Landroidx/fragment/app/l;", "<init>", "()V", "Lcom/disney/wdpro/ma/support/core/graphics/MAColorType;", "colorType", "", "opacity", "getBackgroundColorWithOpacity", "(Lcom/disney/wdpro/ma/support/core/graphics/MAColorType;I)I", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/os/Bundle;", "savedInstanceState", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "view", "", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "Landroid/app/Dialog;", "onCreateDialog", "(Landroid/os/Bundle;)Landroid/app/Dialog;", "Lcom/disney/wdpro/ma/support/ma_loader/MAFullScreenLoaderConfig;", "config", "setConfiguration", "(Lcom/disney/wdpro/ma/support/ma_loader/MAFullScreenLoaderConfig;)V", "onStart", "getTheme", "()I", "Lcom/disney/wdpro/ma/support/ma_loader/MALoaderLayout;", "loaderLayout", "Lcom/disney/wdpro/ma/support/ma_loader/MALoaderLayout;", "Lcom/disney/wdpro/ma/support/ma_loader/MAFullScreenLoaderConfig;", "Lcom/disney/wdpro/ma/view_commons/opacity/MAOpacitySpecTransformer;", "Lcom/disney/wdpro/ma/view_commons/opacity/MAOpacitySpec$MAOpacityPixelValue;", "opacitySpecTransformer", "Lcom/disney/wdpro/ma/view_commons/opacity/MAOpacitySpecTransformer;", "Companion", "ma-loader_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@Instrumented
public final class MAFullScreenLoaderFragment extends l implements TraceFieldInterface {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @NotNull
    public static final String TAG = "MAFullScreenLoader";
    public Trace _nr_trace;

    @Nullable
    private MAFullScreenLoaderConfig config;
    private MALoaderLayout loaderLayout;

    @NotNull
    private final MAOpacitySpecTransformer<MAOpacitySpec.MAOpacityPixelValue> opacitySpecTransformer = new MAOpacitySpecToPixelTransformer();

    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH\u0007R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\n"}, d2 = {"Lcom/disney/wdpro/ma/support/ma_loader/MAFullScreenLoaderFragment$Companion;", "", "<init>", "()V", "TAG", "", "create", "Lcom/disney/wdpro/ma/support/ma_loader/MAFullScreenLoaderFragment;", "config", "Lcom/disney/wdpro/ma/support/ma_loader/MAFullScreenLoaderConfig;", "ma-loader_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @JvmStatic
        @NotNull
        public final MAFullScreenLoaderFragment create(@NotNull MAFullScreenLoaderConfig config) {
            Intrinsics.checkNotNullParameter(config, "config");
            MAFullScreenLoaderFragment mAFullScreenLoaderFragment = new MAFullScreenLoaderFragment();
            mAFullScreenLoaderFragment.setConfiguration(config);
            return mAFullScreenLoaderFragment;
        }

        private Companion() {
        }
    }

    @JvmStatic
    @NotNull
    public static final MAFullScreenLoaderFragment create(@NotNull MAFullScreenLoaderConfig mAFullScreenLoaderConfig) {
        return INSTANCE.create(mAFullScreenLoaderConfig);
    }

    private final int getBackgroundColorWithOpacity(MAColorType colorType, int opacity) {
        return d.l(((Number) ResultKt.successOr(colorType.toColorInt(getContext()), -1)).intValue(), opacity);
    }

    public int getTheme() {
        return R.style.DefaultNoTitleNoActionBarFullScreenTheme;
    }

    @NotNull
    public Dialog onCreateDialog(@Nullable Bundle savedInstanceState) {
        Dialog dialog = new Dialog(requireContext(), getTheme()) { // from class: com.disney.wdpro.ma.support.ma_loader.MAFullScreenLoaderFragment.onCreateDialog.1
            @Override // android.app.Dialog
            @Deprecated(message = "Deprecated in Java")
            public void onBackPressed() {
                o crashHelper;
                Unit unit;
                MAFullScreenLoaderConfig mAFullScreenLoaderConfig = MAFullScreenLoaderFragment.this.config;
                if (mAFullScreenLoaderConfig == null || (crashHelper = mAFullScreenLoaderConfig.getCrashHelper()) == null) {
                    return;
                }
                MAFullScreenLoaderFragment mAFullScreenLoaderFragment = MAFullScreenLoaderFragment.this;
                try {
                    mAFullScreenLoaderFragment.dismiss();
                    r activity = mAFullScreenLoaderFragment.getActivity();
                    if (activity != null) {
                        activity.onBackPressed();
                        unit = Unit.INSTANCE;
                    } else {
                        unit = null;
                    }
                    new Result.Success(unit);
                } catch (Exception e) {
                    crashHelper.recordHandledException(e);
                    new Result.Failure(e);
                }
            }
        };
        setCancelable(false);
        return dialog;
    }

    @Nullable
    public View onCreateView(@NotNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        try {
            TraceMachine.enterMethod(this._nr_trace, "MAFullScreenLoaderFragment#onCreateView", (ArrayList) null);
        } catch (NoSuchFieldError unused) {
            TraceMachine.enterMethod((Trace) null, "MAFullScreenLoaderFragment#onCreateView", (ArrayList) null);
        }
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        View viewInflate = inflater.inflate(R.layout.ma_fragment_full_screen_loader, container, false);
        TraceMachine.exitMethod();
        return viewInflate;
    }

    public void onStart() {
        Dialog dialog;
        Window window;
        super.onStart();
        MAFullScreenLoaderConfig mAFullScreenLoaderConfig = this.config;
        if (mAFullScreenLoaderConfig == null || (dialog = getDialog()) == null || (window = dialog.getWindow()) == null) {
            return;
        }
        window.setWindowAnimations(mAFullScreenLoaderConfig.getLoaderAnimationStyle());
    }

    protected void onStop() {
        super.onStop();
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public void onViewCreated(@NotNull View view, @Nullable Bundle savedInstanceState) throws NoWhenBranchMatchedException {
        Intrinsics.checkNotNullParameter(view, "view");
        super/*androidx.fragment.app.Fragment*/.onViewCreated(view, savedInstanceState);
        MAFullScreenLoaderConfig mAFullScreenLoaderConfig = this.config;
        if (mAFullScreenLoaderConfig == null) {
            dismiss();
            return;
        }
        View viewFindViewById = view.findViewById(R.id.maLoaderLayout);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
        MALoaderLayout mALoaderLayout = (MALoaderLayout) viewFindViewById;
        this.loaderLayout = mALoaderLayout;
        if (mALoaderLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("loaderLayout");
            mALoaderLayout = null;
        }
        mALoaderLayout.setConfiguration(mAFullScreenLoaderConfig.getLoaderLayoutConfig());
        view.setBackgroundColor(getBackgroundColorWithOpacity(mAFullScreenLoaderConfig.getBackgroundColor(), ((MAOpacitySpec.MAOpacityPixelValue) this.opacitySpecTransformer.transform(mAFullScreenLoaderConfig.getBackgroundColorOpacity())).getOpacity()));
    }

    public final void setConfiguration(@NotNull MAFullScreenLoaderConfig config) {
        Intrinsics.checkNotNullParameter(config, "config");
        this.config = config;
    }
}
