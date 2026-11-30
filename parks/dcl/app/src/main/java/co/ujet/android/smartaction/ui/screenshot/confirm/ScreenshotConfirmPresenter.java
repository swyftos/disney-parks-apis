package co.ujet.android.smartaction.ui.screenshot.confirm;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0000\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lco/ujet/android/smartaction/ui/screenshot/confirm/ScreenshotConfirmPresenter;", "Lco/ujet/android/smartaction/ui/screenshot/confirm/ScreenshotConfirmContract$Presenter;", "ujet_basicRelease"}, k = 1, mv = {1, 8, 0})
public final class ScreenshotConfirmPresenter implements ScreenshotConfirmContract.Presenter {
    public final ScreenshotConfirmContract.View a;

    public ScreenshotConfirmPresenter(ScreenshotConfirmContract.View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        this.a = view;
    }
}
