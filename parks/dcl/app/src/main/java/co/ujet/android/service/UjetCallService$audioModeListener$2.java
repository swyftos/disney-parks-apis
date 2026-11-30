package co.ujet.android.service;

import android.media.AudioManager;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "Landroid/media/AudioManager$OnModeChangedListener;", "invoke"}, k = 3, mv = {1, 8, 0}, xi = 48)
public final class UjetCallService$audioModeListener$2 extends Lambda implements Function0<AudioManager.OnModeChangedListener> {
    public final /* synthetic */ UjetCallService a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public UjetCallService$audioModeListener$2(UjetCallService ujetCallService) {
        super(0);
        this.a = ujetCallService;
    }

    @Override // kotlin.jvm.functions.Function0
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final AudioManager.OnModeChangedListener invoke() {
        final UjetCallService ujetCallService = this.a;
        return new AudioManager.OnModeChangedListener() { // from class: co.ujet.android.service.UjetCallService$audioModeListener$2$$ExternalSyntheticLambda0
            @Override // android.media.AudioManager.OnModeChangedListener
            public final void onModeChanged(int i) {
                UjetCallService$audioModeListener$2.a(ujetCallService, i);
            }
        };
    }

    public static final void a(UjetCallService this$0, int i) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        if (i == 2) {
            UjetCallService.a(this$0);
        }
    }
}
