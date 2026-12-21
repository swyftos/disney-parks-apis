package co.ujet.android.smartaction.ui.video.source;

import co.ujet.android.common.TaskCallback;
import co.ujet.android.libs.logger.Logger;
import kotlin.Metadata;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes2.dex */
@Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, d2 = {"co/ujet/android/smartaction/ui/video/source/VideoSourcePresenter$addVideo$1", "Lco/ujet/android/common/TaskCallback;", "", "ujet_basicRelease"}, k = 1, mv = {1, 8, 0})
public final class VideoSourcePresenter$addVideo$1 implements TaskCallback<Integer> {
    public final /* synthetic */ VideoSourcePresenter a;

    public VideoSourcePresenter$addVideo$1(VideoSourcePresenter videoSourcePresenter) {
        this.a = videoSourcePresenter;
    }

    @Override // co.ujet.android.common.TaskCallback
    public final void onTaskFailure() {
        Logger.f("Failed to select the video", new Object[0]);
        VideoSourcePresenter videoSourcePresenter = this.a;
        if (videoSourcePresenter.b.isActive()) {
            videoSourcePresenter.b.i();
        }
        videoSourcePresenter.a();
    }

    @Override // co.ujet.android.common.TaskCallback
    public final void onTaskSuccess(Integer num) {
        Logger.b("Selected the video with local id is %d", Integer.valueOf(num.intValue()));
        if (this.a.b.isActive()) {
            this.a.b.V0();
        }
    }
}
