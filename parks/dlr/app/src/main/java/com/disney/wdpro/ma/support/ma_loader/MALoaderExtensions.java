package com.disney.wdpro.ma.support.ma_loader;

import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.l;
import androidx.fragment.app.r;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes18.dex */
@Deprecated(message = "Legacy MA loader. Declare a full-bleed overlay containing a VistaRadialLoader in the screen's own layout instead of implementing this interface (EXOPT-1188).")
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\bg\u0018\u00002\u00020\u0001J\u001b\u0010\u0006\u001a\u00020\u0005*\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u0003H\u0017¢\u0006\u0004\b\u0006\u0010\u0007J\u0013\u0010\b\u001a\u00020\u0005*\u00020\u0002H\u0017¢\u0006\u0004\b\b\u0010\tJ\u001b\u0010\u0006\u001a\u00020\u0005*\u00020\n2\u0006\u0010\u0004\u001a\u00020\u0003H\u0017¢\u0006\u0004\b\u0006\u0010\u000bJ\u0013\u0010\b\u001a\u00020\u0005*\u00020\nH\u0017¢\u0006\u0004\b\b\u0010\fJ\u001b\u0010\u000e\u001a\u00020\u0005*\u00020\u00022\u0006\u0010\u0004\u001a\u00020\rH\u0017¢\u0006\u0004\b\u000e\u0010\u000fJ\u0013\u0010\u0010\u001a\u00020\u0005*\u00020\u0002H\u0017¢\u0006\u0004\b\u0010\u0010\tJ\u001b\u0010\u000e\u001a\u00020\u0005*\u00020\n2\u0006\u0010\u0004\u001a\u00020\rH\u0017¢\u0006\u0004\b\u000e\u0010\u0011J\u0013\u0010\u0010\u001a\u00020\u0005*\u00020\nH\u0017¢\u0006\u0004\b\u0010\u0010\f¨\u0006\u0012À\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/ma/support/ma_loader/MALoaderExtensions;", "", "Landroidx/fragment/app/Fragment;", "Lcom/disney/wdpro/ma/support/ma_loader/MAFullScreenLoaderConfig;", "config", "", "showMAFullScreenLoader", "(Landroidx/fragment/app/Fragment;Lcom/disney/wdpro/ma/support/ma_loader/MAFullScreenLoaderConfig;)V", "dismissMAFullScreenLoader", "(Landroidx/fragment/app/Fragment;)V", "Landroidx/fragment/app/r;", "(Landroidx/fragment/app/r;Lcom/disney/wdpro/ma/support/ma_loader/MAFullScreenLoaderConfig;)V", "(Landroidx/fragment/app/r;)V", "Lcom/disney/wdpro/ma/support/ma_loader/FullScreenLoaderDialogFragment$Config;", "showFullScreenLoader", "(Landroidx/fragment/app/Fragment;Lcom/disney/wdpro/ma/support/ma_loader/FullScreenLoaderDialogFragment$Config;)V", "dismissFullScreenLoader", "(Landroidx/fragment/app/r;Lcom/disney/wdpro/ma/support/ma_loader/FullScreenLoaderDialogFragment$Config;)V", "ma-loader_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public interface MALoaderExtensions {

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class DefaultImpls {
        @Deprecated(message = "Legacy MA loader. Hide the screen's VistaRadialLoader overlay and stop the loader in the fade's end action instead (EXOPT-1188).")
        @Deprecated
        public static void dismissFullScreenLoader(@NotNull MALoaderExtensions mALoaderExtensions, @NotNull Fragment fragment) {
            Intrinsics.checkNotNullParameter(fragment, "$receiver");
            MALoaderExtensions.super.dismissFullScreenLoader(fragment);
        }

        @Deprecated(message = "Legacy MA loader. Hide the screen's VistaRadialLoader overlay and stop the loader in the fade's end action instead (EXOPT-1188).")
        @Deprecated
        public static void dismissMAFullScreenLoader(@NotNull MALoaderExtensions mALoaderExtensions, @NotNull Fragment fragment) {
            Intrinsics.checkNotNullParameter(fragment, "$receiver");
            MALoaderExtensions.super.dismissMAFullScreenLoader(fragment);
        }

        @Deprecated(message = "Legacy MA loader. Configure the screen's VistaRadialLoader overlay and show it instead (EXOPT-1188).")
        @Deprecated
        public static void showFullScreenLoader(@NotNull MALoaderExtensions mALoaderExtensions, @NotNull Fragment fragment, @NotNull FullScreenLoaderDialogFragment.Config config) {
            Intrinsics.checkNotNullParameter(fragment, "$receiver");
            Intrinsics.checkNotNullParameter(config, "config");
            MALoaderExtensions.super.showFullScreenLoader(fragment, config);
        }

        @Deprecated(message = "Legacy MA loader. Configure the screen's VistaRadialLoader overlay and show it instead (EXOPT-1188).")
        @Deprecated
        public static void showMAFullScreenLoader(@NotNull MALoaderExtensions mALoaderExtensions, @NotNull Fragment fragment, @NotNull MAFullScreenLoaderConfig mAFullScreenLoaderConfig) {
            Intrinsics.checkNotNullParameter(fragment, "$receiver");
            Intrinsics.checkNotNullParameter(mAFullScreenLoaderConfig, "config");
            MALoaderExtensions.super.showMAFullScreenLoader(fragment, mAFullScreenLoaderConfig);
        }

        @Deprecated(message = "Legacy MA loader. Hide the activity's VistaRadialLoader overlay and stop the loader in the fade's end action instead (EXOPT-1188).")
        @Deprecated
        public static void dismissFullScreenLoader(@NotNull MALoaderExtensions mALoaderExtensions, @NotNull r rVar) {
            Intrinsics.checkNotNullParameter(rVar, "$receiver");
            MALoaderExtensions.super.dismissFullScreenLoader(rVar);
        }

        @Deprecated(message = "Legacy MA loader. Hide the activity's VistaRadialLoader overlay and stop the loader in the fade's end action instead (EXOPT-1188).")
        @Deprecated
        public static void dismissMAFullScreenLoader(@NotNull MALoaderExtensions mALoaderExtensions, @NotNull r rVar) {
            Intrinsics.checkNotNullParameter(rVar, "$receiver");
            MALoaderExtensions.super.dismissMAFullScreenLoader(rVar);
        }

        @Deprecated(message = "Legacy MA loader. Configure the activity's VistaRadialLoader overlay and show it instead (EXOPT-1188).")
        @Deprecated
        public static void showFullScreenLoader(@NotNull MALoaderExtensions mALoaderExtensions, @NotNull r rVar, @NotNull FullScreenLoaderDialogFragment.Config config) {
            Intrinsics.checkNotNullParameter(rVar, "$receiver");
            Intrinsics.checkNotNullParameter(config, "config");
            MALoaderExtensions.super.showFullScreenLoader(rVar, config);
        }

        @Deprecated(message = "Legacy MA loader. Configure the activity's VistaRadialLoader overlay and show it instead (EXOPT-1188).")
        @Deprecated
        public static void showMAFullScreenLoader(@NotNull MALoaderExtensions mALoaderExtensions, @NotNull r rVar, @NotNull MAFullScreenLoaderConfig mAFullScreenLoaderConfig) {
            Intrinsics.checkNotNullParameter(rVar, "$receiver");
            Intrinsics.checkNotNullParameter(mAFullScreenLoaderConfig, "config");
            MALoaderExtensions.super.showMAFullScreenLoader(rVar, mAFullScreenLoaderConfig);
        }
    }

    @Deprecated(message = "Legacy MA loader. Hide the screen's VistaRadialLoader overlay and stop the loader in the fade's end action instead (EXOPT-1188).")
    default void dismissFullScreenLoader(@NotNull Fragment fragment) {
        Intrinsics.checkNotNullParameter(fragment, "<this>");
        try {
            FragmentManager childFragmentManager = fragment.getChildFragmentManager();
            Intrinsics.checkNotNullExpressionValue(childFragmentManager, "getChildFragmentManager(...)");
            l lVarO0 = childFragmentManager.o0(FullScreenLoaderDialogFragment.TAG);
            if (lVarO0 != null && (lVarO0 instanceof l) && lVarO0.isAdded()) {
                lVarO0.dismiss();
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Deprecated(message = "Legacy MA loader. Hide the screen's VistaRadialLoader overlay and stop the loader in the fade's end action instead (EXOPT-1188).")
    default void dismissMAFullScreenLoader(@NotNull Fragment fragment) {
        Intrinsics.checkNotNullParameter(fragment, "<this>");
        try {
            FragmentManager childFragmentManager = fragment.getChildFragmentManager();
            Intrinsics.checkNotNullExpressionValue(childFragmentManager, "getChildFragmentManager(...)");
            l lVarO0 = childFragmentManager.o0(MAFullScreenLoaderFragment.TAG);
            if (lVarO0 != null && (lVarO0 instanceof l) && lVarO0.isAdded()) {
                lVarO0.dismiss();
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Deprecated(message = "Legacy MA loader. Configure the screen's VistaRadialLoader overlay and show it instead (EXOPT-1188).")
    default void showFullScreenLoader(@NotNull Fragment fragment, @NotNull FullScreenLoaderDialogFragment.Config config) {
        Intrinsics.checkNotNullParameter(fragment, "<this>");
        Intrinsics.checkNotNullParameter(config, "config");
        try {
            FragmentManager childFragmentManager = fragment.getChildFragmentManager();
            Intrinsics.checkNotNullExpressionValue(childFragmentManager, "getChildFragmentManager(...)");
            childFragmentManager.r().f(FullScreenLoaderDialogFragment.INSTANCE.createNewInstance(config), FullScreenLoaderDialogFragment.TAG).m();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Deprecated(message = "Legacy MA loader. Configure the screen's VistaRadialLoader overlay and show it instead (EXOPT-1188).")
    default void showMAFullScreenLoader(@NotNull Fragment fragment, @NotNull MAFullScreenLoaderConfig mAFullScreenLoaderConfig) {
        Intrinsics.checkNotNullParameter(fragment, "<this>");
        Intrinsics.checkNotNullParameter(mAFullScreenLoaderConfig, "config");
        try {
            FragmentManager childFragmentManager = fragment.getChildFragmentManager();
            Intrinsics.checkNotNullExpressionValue(childFragmentManager, "getChildFragmentManager(...)");
            childFragmentManager.r().f(MAFullScreenLoaderFragment.INSTANCE.create(mAFullScreenLoaderConfig), MAFullScreenLoaderFragment.TAG).m();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Deprecated(message = "Legacy MA loader. Configure the activity's VistaRadialLoader overlay and show it instead (EXOPT-1188).")
    default void showFullScreenLoader(@NotNull r rVar, @NotNull FullScreenLoaderDialogFragment.Config config) {
        Intrinsics.checkNotNullParameter(rVar, "<this>");
        Intrinsics.checkNotNullParameter(config, "config");
        try {
            FragmentManager supportFragmentManager = rVar.getSupportFragmentManager();
            Intrinsics.checkNotNullExpressionValue(supportFragmentManager, "getSupportFragmentManager(...)");
            supportFragmentManager.r().f(FullScreenLoaderDialogFragment.INSTANCE.createNewInstance(config), FullScreenLoaderDialogFragment.TAG).m();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Deprecated(message = "Legacy MA loader. Configure the activity's VistaRadialLoader overlay and show it instead (EXOPT-1188).")
    default void showMAFullScreenLoader(@NotNull r rVar, @NotNull MAFullScreenLoaderConfig mAFullScreenLoaderConfig) {
        Intrinsics.checkNotNullParameter(rVar, "<this>");
        Intrinsics.checkNotNullParameter(mAFullScreenLoaderConfig, "config");
        try {
            FragmentManager supportFragmentManager = rVar.getSupportFragmentManager();
            Intrinsics.checkNotNullExpressionValue(supportFragmentManager, "getSupportFragmentManager(...)");
            supportFragmentManager.r().f(MAFullScreenLoaderFragment.INSTANCE.create(mAFullScreenLoaderConfig), MAFullScreenLoaderFragment.TAG).m();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Deprecated(message = "Legacy MA loader. Hide the activity's VistaRadialLoader overlay and stop the loader in the fade's end action instead (EXOPT-1188).")
    default void dismissFullScreenLoader(@NotNull r rVar) {
        Intrinsics.checkNotNullParameter(rVar, "<this>");
        try {
            FragmentManager supportFragmentManager = rVar.getSupportFragmentManager();
            Intrinsics.checkNotNullExpressionValue(supportFragmentManager, "getSupportFragmentManager(...)");
            l lVarO0 = supportFragmentManager.o0(FullScreenLoaderDialogFragment.TAG);
            if (lVarO0 != null && (lVarO0 instanceof l) && lVarO0.isAdded()) {
                lVarO0.dismiss();
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Deprecated(message = "Legacy MA loader. Hide the activity's VistaRadialLoader overlay and stop the loader in the fade's end action instead (EXOPT-1188).")
    default void dismissMAFullScreenLoader(@NotNull r rVar) {
        Intrinsics.checkNotNullParameter(rVar, "<this>");
        try {
            FragmentManager supportFragmentManager = rVar.getSupportFragmentManager();
            Intrinsics.checkNotNullExpressionValue(supportFragmentManager, "getSupportFragmentManager(...)");
            l lVarO0 = supportFragmentManager.o0(MAFullScreenLoaderFragment.TAG);
            if (lVarO0 != null && (lVarO0 instanceof l) && lVarO0.isAdded()) {
                lVarO0.dismiss();
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
